package utils;

import org.testng.Assert;

/**
 * Utility class for custom assertions
 */
public class AssertionUtils {

    /**
     * Assert that two objects are equal
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

    /**
     * Assert that condition is true
     */
    public static void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    /**
     * Assert that condition is false
     */
    public static void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    /**
     * Assert that object is not null
     */
    public static void assertNotNull(Object object, String message) {
        Assert.assertNotNull(object, message);
    }

    /**
     * Assert that object is null
     */
    public static void assertNull(Object object, String message) {
        Assert.assertNull(object, message);
    }

    /**
     * Assert that string contains substring
     */
    public static void assertStringContains(String str, String substring, String message) {
        assertTrue(str != null && str.contains(substring), message);
    }

    /**
     * Assert that two strings are equal (case-insensitive)
     */
    public static void assertEqualsIgnoreCase(String actual, String expected, String message) {
        assertTrue(actual != null && actual.equalsIgnoreCase(expected), message);
    }

    /**
     * Assert that number is greater than
     */
    public static void assertGreaterThan(int actual, int expected, String message) {
        assertTrue(actual > expected, message);
    }

    /**
     * Assert that number is less than
     */
    public static void assertLessThan(int actual, int expected, String message) {
        assertTrue(actual < expected, message);
    }
}

