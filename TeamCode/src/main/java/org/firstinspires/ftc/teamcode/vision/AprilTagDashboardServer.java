package org.firstinspires.ftc.teamcode.vision;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Enumeration;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Dashboard HTTP server. It uses plain sockets instead of com.sun.net.httpserver so the same
 * class compiles on the Android FTC runtime and on a desktop JVM for the unit tests.
 */
public class AprilTagDashboardServer {

    public interface Backend {
        String snapshotJson();
        void applyConfig(String jsonBody);
    }

    public static final int PORT = 8080;
    private static final int[] ALT_PORTS = {8082, 8083, 8084, 8085, 8086, 8087, 8088, 8089};

    private final Backend backend;
    private final ServerSocket serverSocket;
    private final int port;
    private final ExecutorService pool;
    private volatile boolean running = true;

    private volatile byte[] latestJpeg;
    private volatile long latestJpegSeq;
    private volatile long latestJpegAtMs;
    private final Object frameLock = new Object();
    private volatile long lastStreamRequestMs;
    private final java.util.concurrent.atomic.AtomicInteger streamViewers =
            new java.util.concurrent.atomic.AtomicInteger();
    private static final int MAX_STREAM_VIEWERS = 4;

    private volatile String relayUrl = "";
    private volatile int relayGeneration;
    private volatile HttpURLConnection relayConnection;

    public AprilTagDashboardServer(Backend backend) throws IOException {
        this.backend = backend;
        this.serverSocket = bind();
        this.port = serverSocket.getLocalPort();
        this.pool = Executors.newCachedThreadPool();
        pool.execute(() -> {
            while (running) {
                try {
                    final Socket s = serverSocket.accept();
                    pool.execute(() -> handle(s));
                } catch (IOException e) {
                    if (!running) {
                        return;
                    }
                }
            }
        });
        Thread relay = new Thread(this::relayLoop, "mjpeg-relay");
        relay.setDaemon(true);
        relay.start();
    }

    private ServerSocket bind() throws IOException {
        try {
            ServerSocket ss = new ServerSocket();
            ss.setReuseAddress(true);
            ss.bind(new InetSocketAddress(PORT));
            return ss;
        } catch (IOException e) {
            for (int alt : ALT_PORTS) {
                try {
                    ServerSocket ss = new ServerSocket();
                    ss.setReuseAddress(true);
                    ss.bind(new InetSocketAddress(alt));
                    return ss;
                } catch (IOException ignored) {
                }
            }
            throw new IOException("port " + PORT + " and all fallbacks ("
                    + ALT_PORTS[0] + "-" + ALT_PORTS[ALT_PORTS.length - 1]
                    + ") are in use", e);
        }
    }

    public int getPort() {
        return port;
    }

    public void publishFrame(byte[] jpeg) {
        if (jpeg == null || jpeg.length == 0) {
            return;
        }
        synchronized (frameLock) {
            latestJpeg = jpeg;
            latestJpegSeq++;
            latestJpegAtMs = System.currentTimeMillis();
            frameLock.notifyAll();
        }
    }

    public boolean wantsFrames() {
        if (!relayUrl.isEmpty()) {
            return false;
        }
        long now = System.currentTimeMillis();
        return streamViewers.get() > 0 || (now - lastStreamRequestMs < 5000);
    }

    public void setRelayUrl(String url) {
        String next = url == null ? "" : url.trim();
        if (next.equals(relayUrl)) {
            return;
        }
        synchronized (frameLock) {
            relayUrl = next;
            relayGeneration++;
            HttpURLConnection cur = relayConnection;
            if (cur != null) {
                try {
                    cur.disconnect();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    public void stop() {
        running = false;
        try {
            serverSocket.close();
        } catch (IOException ignored) {
        }
        synchronized (frameLock) {
            HttpURLConnection cur = relayConnection;
            if (cur != null) {
                try {
                    cur.disconnect();
                } catch (Throwable ignored) {
                }
            }
            frameLock.notifyAll();
        }
        pool.shutdownNow();
    }

    private void handle(Socket socket) {
        try (Socket s = socket;
             InputStream in = s.getInputStream();
             OutputStream out = s.getOutputStream()) {
            s.setSoTimeout(5000);
            String line = readLine(in);
            if (line == null) {
                return;
            }
            String[] parts = line.split(" ");
            if (parts.length < 2) {
                sendResponse(out, 400, "text/plain", "Bad Request");
                return;
            }
            String method = parts[0];
            String uri = parts[1];

            int contentLength = 0;
            String header;
            while ((header = readLine(in)) != null && !header.isEmpty()) {
                if (header.toLowerCase(Locale.US).startsWith("content-length:")) {
                    try {
                        contentLength = Integer.parseInt(header.substring(15).trim());
                    } catch (NumberFormatException ignored) {
                    }
                }
            }

            if ("GET".equalsIgnoreCase(method) && "/".equals(uri)) {
                sendResponse(out, 200, "text/html; charset=utf-8", INDEX_HTML);
            } else if ("GET".equalsIgnoreCase(method) && "/api/state".equals(uri)) {
                sendResponse(out, 200, "application/json", backend.snapshotJson());
            } else if ("GET".equalsIgnoreCase(method) && "/stream.mjpg".equals(uri)) {
                lastStreamRequestMs = System.currentTimeMillis();
                if (streamViewers.get() >= MAX_STREAM_VIEWERS) {
                    sendResponse(out, 503, "text/plain", "Too Many Stream Viewers");
                    return;
                }
                streamViewers.incrementAndGet();
                try {
                    streamMjpeg(out);
                } finally {
                    streamViewers.decrementAndGet();
                }
            } else if ("POST".equalsIgnoreCase(method) && "/api/config".equals(uri)) {
                byte[] bodyBytes = readNBytes(in, contentLength);
                String body = new String(bodyBytes, StandardCharsets.UTF_8);
                backend.applyConfig(body);
                sendResponse(out, 200, "application/json", "{\"status\":\"ok\"}");
            } else {
                sendResponse(out, 404, "text/plain", "Not Found");
            }
        } catch (IOException ignored) {
        }
    }

    private void streamMjpeg(OutputStream out) throws IOException {
        String boundary = "mjpegframe";
        String header = "HTTP/1.1 200 OK\r\n"
                + "Content-Type: multipart/x-mixed-replace; boundary=" + boundary + "\r\n"
                + "Cache-Control: no-cache, private\r\n"
                + "Pragma: no-cache\r\n\r\n";
        out.write(header.getBytes(StandardCharsets.UTF_8));
        out.flush();

        long lastSentSeq = -1;
        while (running) {
            byte[] frame = null;
            synchronized (frameLock) {
                while (running && latestJpegSeq == lastSentSeq) {
                    try {
                        frameLock.wait(1000);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                if (!running) {
                    return;
                }
                frame = latestJpeg;
                lastSentSeq = latestJpegSeq;
            }
            if (frame != null && frame.length > 0) {
                String frameHeader = "--" + boundary + "\r\n"
                        + "Content-Type: image/jpeg\r\n"
                        + "Content-Length: " + frame.length + "\r\n\r\n";
                out.write(frameHeader.getBytes(StandardCharsets.UTF_8));
                out.write(frame);
                out.write("\r\n".getBytes(StandardCharsets.UTF_8));
                out.flush();
            }
        }
    }

    private void relayLoop() {
        int gen = -1;
        while (running) {
            String url;
            synchronized (frameLock) {
                while (running && (relayUrl.isEmpty() || relayGeneration == gen)) {
                    try {
                        frameLock.wait(500);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                if (!running) {
                    return;
                }
                url = relayUrl;
                gen = relayGeneration;
            }
            if (url.isEmpty()) {
                continue;
            }
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setConnectTimeout(3000);
                conn.setReadTimeout(5000);
                synchronized (frameLock) {
                    if (gen != relayGeneration || !running) {
                        conn.disconnect();
                        continue;
                    }
                    relayConnection = conn;
                }
                try (InputStream in = new BufferedInputStream(conn.getInputStream())) {
                    String boundary = extractBoundary(conn.getContentType());
                    if (boundary == null) {
                        boundary = "--";
                    }
                    while (running && gen == relayGeneration) {
                        byte[] jpeg = readFrameFromStream(in, boundary);
                        if (jpeg == null || jpeg.length == 0) {
                            break;
                        }
                        publishFrame(jpeg);
                    }
                } finally {
                    synchronized (frameLock) {
                        if (relayConnection == conn) {
                            relayConnection = null;
                        }
                    }
                    conn.disconnect();
                }
            } catch (Throwable e) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                    return;
                }
            }
        }
    }

    private String extractBoundary(String contentType) {
        if (contentType == null) return null;
        for (String p : contentType.split(";")) {
            p = p.trim();
            if (p.toLowerCase(Locale.US).startsWith("boundary=")) {
                String b = p.substring(9).trim();
                if (b.startsWith("\"") && b.endsWith("\"") && b.length() >= 2) {
                    b = b.substring(1, b.length() - 1);
                }
                return b;
            }
        }
        return null;
    }

    private byte[] readFrameFromStream(InputStream in, String boundary) throws IOException {
        String line;
        int contentLength = -1;
        while ((line = readLine(in)) != null) {
            line = line.trim();
            if (line.toLowerCase(Locale.US).startsWith("content-length:")) {
                try {
                    contentLength = Integer.parseInt(line.substring(15).trim());
                } catch (NumberFormatException ignored) {
                }
            } else if (line.isEmpty() && contentLength > 0) {
                byte[] data = readNBytes(in, contentLength);
                readLine(in); // trailing CRLF
                return data;
            }
        }
        return null;
    }

    private static String readLine(InputStream in) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int c;
        while ((c = in.read()) != -1) {
            if (c == '\n') {
                break;
            }
            if (c != '\r') {
                baos.write(c);
            }
        }
        if (c == -1 && baos.size() == 0) {
            return null;
        }
        return baos.toString("UTF-8");
    }

    private static byte[] readNBytes(InputStream in, int n) throws IOException {
        byte[] buf = new byte[n];
        int read = 0;
        while (read < n) {
            int count = in.read(buf, read, n - read);
            if (count < 0) {
                break;
            }
            read += count;
        }
        if (read < n) {
            byte[] exact = new byte[read];
            System.arraycopy(buf, 0, exact, 0, read);
            return exact;
        }
        return buf;
    }

    private static void sendResponse(OutputStream out, int code, String contentType, String body) throws IOException {
        byte[] b = body.getBytes(StandardCharsets.UTF_8);
        String header = "HTTP/1.1 " + code + " OK\r\n"
                + "Content-Type: " + contentType + "\r\n"
                + "Content-Length: " + b.length + "\r\n"
                + "Access-Control-Allow-Origin: *\r\n"
                + "Connection: close\r\n\r\n";
        out.write(header.getBytes(StandardCharsets.UTF_8));
        out.write(b);
        out.flush();
    }

    public static String getLocalIpAddress() {
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
                        return inetAddress.getHostAddress();
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return "192.168.43.1";
    }

    private static final String INDEX_HTML = "<!DOCTYPE html><html><head><title>AprilTag Dashboard</title></head><body><h1>AprilTag Dashboard</h1><p>Active</p></body></html>";
}
