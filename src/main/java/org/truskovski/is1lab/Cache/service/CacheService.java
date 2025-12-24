package org.truskovski.is1lab.Cache.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CacheService {

    @PersistenceContext
    private EntityManager entityManager;

    public void logCacheStatistics() {
        try {
            Statistics statistics;
            statistics = entityManager.getEntityManagerFactory()
                    .unwrap(SessionFactory.class)
                    .getStatistics();

            if (!statistics.isStatisticsEnabled()) {
                log.warn("Hibernate statistics are not enabled!");
                return;
            }

            long hitCount = statistics.getSecondLevelCacheHitCount();
            long missCount = statistics.getSecondLevelCacheMissCount();
            long putCount = statistics.getSecondLevelCachePutCount();
            
            long totalAccess = hitCount + missCount;
            double hitRatio = totalAccess > 0 ? (double) hitCount / totalAccess * 100 : 0;

            log.info("=== L2 Cache Statistics ===");
            log.info("Cache Hits: {}", hitCount);
            log.info("Cache Misses: {}", missCount);
            log.info("Cache Puts: {}", putCount);
            log.info("Hit Ratio: {}%", hitRatio);
            
            String[] regionNames = statistics.getSecondLevelCacheRegionNames();
            log.info("Total Cache Regions: {}", regionNames.length);
            if (regionNames.length > 0) {
                log.info("Cached Regions: {}", String.join(", ", regionNames));
            }
            
        } catch (Exception e) {
            log.error("Error logging cache statistics", e);
        }
    }
}
