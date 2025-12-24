package org.truskovski.is1lab.Cache;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.truskovski.is1lab.Cache.service.CacheService;

@Aspect
@Component
@Slf4j
@Getter
@RequiredArgsConstructor
public class CacheLogger {

    private boolean loggingEnabled = true;

    private final CacheService cacheService;

    @Around("execution(* org.truskovski.is1lab.store.repository.*.*(..))")
    public Object logCacheStatistics(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed();
        
        if (loggingEnabled) {
            String methodName = joinPoint.getSignature().toShortString();
            log.debug("Cache statistics after calling: {}", methodName);
            cacheService.logCacheStatistics();
        }
        
        return result;
    }

    public void enableLogging() {
        this.loggingEnabled = true;
        log.info("Cache statistics logging ENABLED");
    }

    public void disableLogging() {
        this.loggingEnabled = false;
        log.info("Cache statistics logging DISABLED");
    }

}
