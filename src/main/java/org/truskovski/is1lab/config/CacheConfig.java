package org.truskovski.is1lab.config;

import org.infinispan.configuration.cache.CacheMode;
import org.infinispan.configuration.cache.ConfigurationBuilder;
import org.infinispan.configuration.global.GlobalConfigurationBuilder;
import org.infinispan.manager.DefaultCacheManager;
import org.infinispan.manager.EmbeddedCacheManager;
import org.infinispan.protostream.SerializationContextInitializer;
import org.infinispan.commons.dataconversion.MediaType;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.CacheManager;
import javax.cache.spi.CachingProvider;
import javax.cache.Caching;
import java.net.URI;
import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public EmbeddedCacheManager infinispanCacheManager() {
        GlobalConfigurationBuilder global = new GlobalConfigurationBuilder();
        global.nonClusteredDefault();
        global.cacheManagerName("hibernate-cache-manager");
        global.security().authorization().disable();
        global.serialization()
                .marshaller(new org.infinispan.commons.marshall.JavaSerializationMarshaller())
                .allowList()
                .addRegexps("org.hibernate.cache.internal.*", "org.truskovski.is1lab.*", "java.time.*");

        DefaultCacheManager cacheManager = new DefaultCacheManager(global.build());

        ConfigurationBuilder entityCacheConfig = new ConfigurationBuilder();
        entityCacheConfig
                .clustering().cacheMode(CacheMode.LOCAL)
                .encoding().mediaType(MediaType.APPLICATION_OBJECT_TYPE)  // важно!
                .memory()
                .maxCount(1000)
                .expiration()
                .lifespan(10, TimeUnit.MINUTES)
                .maxIdle(5, TimeUnit.MINUTES)
                .statistics()
                .enable();

        cacheManager.defineConfiguration("default", entityCacheConfig.build());
        cacheManager.defineConfiguration("entity-cache", entityCacheConfig.build());
        cacheManager.defineConfiguration("org.truskovski.is1lab.store.entity.Route", entityCacheConfig.build());
        cacheManager.defineConfiguration("org.truskovski.is1lab.store.entity.Location", entityCacheConfig.build());
        cacheManager.defineConfiguration("org.truskovski.is1lab.store.entity.Coordinates", entityCacheConfig.build());
        cacheManager.defineConfiguration("org.truskovski.is1lab.store.entity.ImportStory", entityCacheConfig.build());

        ConfigurationBuilder queryCacheConfig = new ConfigurationBuilder();
        queryCacheConfig
                .clustering().cacheMode(CacheMode.LOCAL)
                .encoding().mediaType(MediaType.APPLICATION_OBJECT_TYPE)  // обязательно
                .memory()
                .maxCount(500)
                .expiration()
                .lifespan(5, TimeUnit.MINUTES)
                .statistics()
                .enable();

        cacheManager.defineConfiguration("query-cache", queryCacheConfig.build());
        cacheManager.defineConfiguration("default-query-results-region", queryCacheConfig.build());
        cacheManager.defineConfiguration("default-update-timestamps-region", queryCacheConfig.build());

        return cacheManager;
    }

    @Bean
    public org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer hibernatePropertiesCustomizer(CacheManager cacheManager) {
        return properties -> {
            properties.put("hibernate.javax.cache.cache_manager", cacheManager);
            properties.put("hibernate.jcache.cache_manager", cacheManager);
        };
    }

    @Bean
    public CacheManager jCacheManager(EmbeddedCacheManager infinispanCacheManager) {
        return new org.infinispan.jcache.embedded.JCacheManager(
                URI.create(infinispanCacheManager.getCacheManagerConfiguration().cacheManagerName()),
                infinispanCacheManager,
                Caching.getCachingProvider()
        );
    }
}
