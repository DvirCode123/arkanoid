package utils;

/**
 * A utility class for comparing double values with a tolerance defined by EPSILON.
 * This class provides methods to compare double values for equality and
 * to determine their relative ordering (greater than, less than, or equal).
 */
public class DoubleComparator {
    private static final double EPSILON = 1e-6;

    /**
     * Compares two double values for equality with a tolerance defined by EPSILON.
     *
     * @param a the first double value to compare
     * @param b the second double value to compare
     * @return true if the absolute difference between a and b is less than EPSILON, false otherwise
     */
    public static boolean areEqual(double a, double b) {
        return Math.abs(a - b) < EPSILON;
    }

    /**
     * Compares two double values to determine if the first value is strictly less than the second,
     * considering a tolerance for equality defined by the {@code areEqual} method.
     *
     * @param a the first double value to compare
     * @param b the second double value to compare
     * @return {@code true} if the first value is strictly less than the second value,
     *         and they are not considered equal within the defined tolerance; {@code false} otherwise
     */
    public static boolean lessThan(double a, double b) {
        return a < b && !areEqual(a, b);
    }

    /**
     * Determines if the first double value is less than or equal to the second double value.
     * The comparison considers a tolerance for equality defined by the {@code areEqual} method.
     *
     * @param a the first double value to compare
     * @param b the second double value to compare
     * @return {@code true} if the first value is strictly less than or approximately equal
     *         to the second value; otherwise, {@code false}
     */
    public static boolean lessThanOrEqual(double a, double b) {
        return a < b || areEqual(a, b);
    }

    /**
     * Determines if the first double value is strictly greater than the second double value.
     * The comparison considers a tolerance for equality defined by the {@code areEqual} method.
     *
     * @param a the first double value to compare
     * @param b the second double value to compare
     * @return {@code true} if the first value is strictly greater than the second value,
     *         and they are not considered equal within the defined tolerance; {@code false} otherwise
     */
    public static boolean greaterThan(double a, double b) {
        return a > b && !areEqual(a, b);
    }

    /**
     * Determines if the first double value is greater than or equal to the second double value.
     * The comparison considers a tolerance for equality as defined by the {@code areEqual} method.
     *
     * @param a the first double value to compare
     * @param b the second double value to compare
     * @return {@code true} if the first value is strictly greater than or approximately equal
     *         to the second value within the defined tolerance; {@code false} otherwise
     */
    public static boolean greaterThanOrEqual(double a, double b) {
        return a > b || areEqual(a, b);
    }
}
