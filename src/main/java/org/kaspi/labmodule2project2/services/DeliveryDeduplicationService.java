package org.kaspi.labmodule2project2.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class DeliveryDeduplicationService {

    private static final Duration TTL = Duration.ofSeconds(2);

    private final StringRedisTemplate redisTemplate;

    public boolean tryAcquire(String key) {
        Boolean success = redisTemplate.opsForValue()
                .setIfAbsent(key, "1", TTL);

        return Boolean.TRUE.equals(success);
    }
}

