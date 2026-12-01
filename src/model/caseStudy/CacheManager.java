package model.caseStudy;

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

public enum CacheManager {

    INSTANCE;


    // cache entry with expiry time
    private record CacheEntry(String value, Instant expiry) {
        boolean isExpired() {
            return expiry != null && Instant.now().isAfter(expiry);
        }
    }

    // concurrentHashMap for thread safe operations
    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();

    // add the expiry to the entry if provided and save the cacheEntry
    public void put(String key, String value, long ttlSeconds) {
        Instant expiry = ttlSeconds > 0 ? Instant.now().plusSeconds(ttlSeconds) : null;
        cache.put(key, new CacheEntry(value, expiry));
    }

    // overloaded method for saving no expiry data
    public void put(String key, String value) {
        put(key, value, 0);
    }

    public String getValue(String key) {
        CacheEntry cacheEntry = cache.get(key);
        if(cacheEntry == null) return null;
        if(cacheEntry.isExpired()) {
            cache.remove(key);
            return null;
        }
        return cacheEntry.value;
    }

    public void remove(String key) {
        cache.remove(key);
    }

    // get the size by removing the expired data
    public int size() {
        cache.entrySet().removeIf(e -> e.getValue().isExpired());
        return cache.size();
    }
}
