package org.firstinspires.ftc.teamcode.vision;

import android.graphics.Canvas;

import org.firstinspires.ftc.robotcore.internal.camera.calibration.CameraCalibration;
import org.firstinspires.ftc.vision.VisionProcessor;
import org.opencv.core.Core;
import org.opencv.core.Mat;

/**
 * Rotates every frame 180 degrees in place while {@code config.flipUpsideDown} is on,
 * for a camera mounted upside down.
 */
public class UpsideDownFlipProcessor implements VisionProcessor {

    private final AprilTagConfig config;
    private final Mat rotated = new Mat();

    public UpsideDownFlipProcessor(AprilTagConfig config) {
        this.config = config;
    }

    @Override
    public void init(int width, int height, CameraCalibration calibration) {
    }

    @Override
    public Object processFrame(Mat frame, long captureTimeNanos) {
        if (frame != null && !frame.empty() && config != null && config.flipUpsideDown) {
            Core.rotate(frame, rotated, Core.ROTATE_180);
            rotated.copyTo(frame);
        }
        return null;
    }

    @Override
    public void onDrawFrame(Canvas canvas, int onscreenWidth, int onscreenHeight,
                            float scaleBmpPxToCanvasPx, float scaleCanvasDensity,
                            Object userContext) {
    }
}
