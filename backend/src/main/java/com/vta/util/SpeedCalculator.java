package com.vta.util;

public final class SpeedCalculator {

    private SpeedCalculator() {}

    /**
     * Estimate speed in km/h based on pixel displacement and calibration factor.
     * @param pixelDistance distance traveled in pixels between frames
     * @param calibrationFactor meters per pixel (from camera calibration)
     * @param timeDeltaSeconds time between frames in seconds
     * @return speed in km/h
     */
    public static double estimateSpeed(double pixelDistance, double calibrationFactor, double timeDeltaSeconds) {
        if (timeDeltaSeconds <= 0) return 0;
        double distanceMeters = pixelDistance * calibrationFactor;
        double speedMps = distanceMeters / timeDeltaSeconds;
        return speedMps * 3.6; // Convert m/s to km/h
    }

    public static boolean isOverspeed(double speed, double speedLimit) {
        return speed > speedLimit;
    }

    public static double calculateAverageSpeed(double totalDistance, long totalTimeSeconds) {
        if (totalTimeSeconds <= 0) return 0;
        return (totalDistance / totalTimeSeconds) * 3.6;
    }
}
