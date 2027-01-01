package com.utils;

/**
 * Numeric validation and range helpers.
 *
 * <p>Previously duplicated as private {@code clamp} overloads in
 * {@code Settings}; extracted so every config/range check uses one
 * implementation.</p>
 */
public final class MathUtils {

    private MathUtils() {
    }

    /** Constrains {@code value} to {@code [min, max]}. */
    public static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    /** Constrains {@code value} to {@code [min, max]}. */
    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
