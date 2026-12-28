package com.authsamples.api.middleware.claims;

import java.time.Instant;
import java.util.concurrent.TimeUnit;
import org.cache2k.Cache;
import org.cache2k.Cache2kBuilder;
import org.cache2k.event.CacheEntryExpiredListener;
import org.slf4j.Logger;
import com.authsamples.api.middleware.logging.LoggerFactory;

/*
 * A singleton memory cache for extra authorization values
 */
public class AuthorizationCache {

    private final Cache<String, ExtraAuthorizationData> cache;
    private final int timeToLiveMinutes;
    private final Logger debugLogger;

    public AuthorizationCache(LoggerFactory loggerFactory) {

        this.timeToLiveMinutes = 15;
        this.debugLogger = loggerFactory.getDebugLogger(AuthorizationCache.class);

        // Output expiry debug messages here if required
        CacheEntryExpiredListener<String, ExtraAuthorizationData> listener = (cache, cacheEntry) -> {
            var message = String.format(
                    "Expired item has been removed from the cache (hash: %s)",
                    cacheEntry.getKey());

            if (this.debugLogger != null) {
                this.debugLogger.debug(message);
            }
        };

        // Create the cache with a default entry expiry time
        this.cache = new Cache2kBuilder<String, ExtraAuthorizationData>() {
        }
                .name("extraAuthorizationData")
                .expireAfterWrite(timeToLiveMinutes, TimeUnit.MINUTES)
                .addListener(listener)
                .build();
    }

    /*
     * Add an item to the cache and do not exceed the token's expiry or the configured time to live
     */
    public void setUserAttributes(String accessTokenHash, ExtraAuthorizationData data, int expiry) {

        var epochSeconds = Instant.now().getEpochSecond();
        var secondsToCache = expiry - epochSeconds;
        if (secondsToCache > 0) {

            var secondsMultiplier = 60;
            var maxExpirySeconds =
                    Instant.now().getEpochSecond() + (long) this.timeToLiveMinutes * secondsMultiplier;
            if (secondsToCache > maxExpirySeconds) {
                secondsToCache = maxExpirySeconds;
            }

            if (this.debugLogger != null) {
                this.debugLogger.debug(String.format(
                        "Adding item to cache for %d seconds (hash: %s)",
                        secondsToCache,
                        accessTokenHash));
            }

            var futureExpiryMilliseconds = (epochSeconds + secondsToCache) * 1000;
            cache.invoke(accessTokenHash, e -> e.setValue(data).setExpiryTime(futureExpiryMilliseconds));
        }
    }

    /*
     * Get an item from the cache for this token's hash, or return null if not found
     */
    public ExtraAuthorizationData getUserAttributes(String accessTokenHash) {

        var data = cache.get(accessTokenHash);
        if (data == null) {

            if (this.debugLogger != null) {
                return null;
            }
        }

        if (this.debugLogger != null) {
            this.debugLogger.debug(
                    String.format("Found existing item in cache (hash: %s)", accessTokenHash));
        }

        return data;
    }
}
