package tests;

public class TestUtils {
    public static void assertEquals(int expected, int actual, String msg) {
        if (expected != actual) {
            throw new AssertionError(msg + " | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void assertEquals(String expected, String actual, String msg) {
        if ((expected == null && actual != null) || (expected != null && !expected.equals(actual))) {
            throw new AssertionError(msg + " | expected=" + expected + ", actual=" + actual);
        }
    }

    public static void assertArrayEquals(int[] expected, int[] actual, String msg) {
        if (expected == null && actual == null) return;
        if (expected == null || actual == null || expected.length != actual.length) {
            throw new AssertionError(msg + " | arrays differ in length or null");
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                throw new AssertionError(msg + " | arrays differ at index " + i + ": expected=" + expected[i] + ", actual=" + actual[i]);
            }
        }
    }

    public static void assertTrue(boolean condition, String msg) {
        if (!condition) throw new AssertionError(msg + " | expected true but was false");
    }

    public static void assertFalse(boolean condition, String msg) {
        if (condition) throw new AssertionError(msg + " | expected false but was true");
    }
}
