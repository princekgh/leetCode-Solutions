package problems;

import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

public class RateLimiter {
    private final int maxRequests;
    private final long durationWindowMillis;
    private final ConcurrentHashMap<String, Deque<Long>> clientRequests;
    private final long cleanupIntervalMillis;
    private long lastCleanupTime;

    public RateLimiter(int maxRequests, int durationWindowSeconds) {
        this.maxRequests = maxRequests;
        this.durationWindowMillis = durationWindowSeconds * 1000L;
        this.clientRequests = new ConcurrentHashMap<>();
        this.cleanupIntervalMillis = durationWindowMillis * 2;
        this.lastCleanupTime = System.currentTimeMillis();
    }

    // method tryAcquire to return true and false boolean value
    public boolean tryAcquire(String key) {
        long currentTime = System.currentTimeMillis();
        
        // Periodic cleanup performed
        if (currentTime - lastCleanupTime > cleanupIntervalMillis) {
            cleanup();
            lastCleanupTime = currentTime;
        }

        clientRequests.putIfAbsent(key, new ConcurrentLinkedDeque<>());
        Deque<Long> timestamps = clientRequests.get(key);

        synchronized (timestamps) {
            while (!timestamps.isEmpty() && currentTime - timestamps.peekFirst() > durationWindowMillis) {
                timestamps.pollFirst();
            }

            if (timestamps.size() < maxRequests) {
                timestamps.addLast(currentTime);
                return true;
            } else {
                return false;
            }
        }
    }
 // cleaning method added

    public void cleanup() {
        long currentTime = System.currentTimeMillis();
        clientRequests.entrySet().removeIf(entry -> {
            Deque<Long> timestamps = entry.getValue();
            synchronized (timestamps) {
                while (!timestamps.isEmpty() && currentTime - timestamps.peekFirst() > durationWindowMillis) {
                    timestamps.pollFirst();
                }
                return timestamps.isEmpty();
            }
        });
    }
}

/**
 * -----  Explained my logic of code
 *
 * 1. Time Complexity:
 * - tryAcquire(String key): O(N) where N is the maxRequests. In the worst case, we might need to remove all
 *   existing timestamps if they have expired. However, since we only store up to `maxRequests + 1 elements,
 *   this is bounded to O(1).
 *
 * 2. Space Complexity:
 * - O(K * N): We store a list of timestamps for each unique key. The memory growth is controlled by the cleanup()
 *   method which removes expired timestamps and entries with no active requests.
 *
 * 3. Why this approach Sliding Window Log method is being used
 * - Accuracy: Unlike Fixed Window counters, Sliding Window Log prevents bursts at the edge of window boundaries
 *   by tracking exact timestamps. It ensures that at any point in time T, the number of requests in [T - window, T]
 *   never exceeds maxRequests.
 * - **Memory Efficiency**: By using `pollFirst()` on the `Deque`, we efficiently discard old data.
 *
 * #### 4. Thread Safety Handling:
 * - Key-level Concurrency: I have used ConcurrentHashMap to allow multiple threads to access different keys simultaneously
 *   without blocking each other.
 * - Atomic Operations logic being used : The use of synchronized(timestamps) blocks on the individual Deque instances. This ensures that
 *   the check-before-act logic (cleaning expired logs and then checking size) is atomic for a specific user,
 *   preventing race conditions where multiple threads might over-allocate requests for the same key.
 */
