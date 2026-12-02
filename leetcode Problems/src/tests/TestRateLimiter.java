package tests;
import problems.RateLimiter;
import org.junit.jupiter.api.Test;
import static tests.TestUtils.assertFalse;
import static tests.TestUtils.assertTrue;

public class TestRateLimiter {

    @Test
    void testRequestAllowed() {
        RateLimiter rateLimiter = new RateLimiter(3, 10);
        assertTrue(rateLimiter.tryAcquire("user1"), "First request should be allowed");
    }

    @Test
    void testRequestDenied() {
        RateLimiter rateLimiter = new RateLimiter(1, 10);
        rateLimiter.tryAcquire("user1"); // Use the first request
        assertFalse(rateLimiter.tryAcquire("user1"), "Second request should be denied");
    }
}
