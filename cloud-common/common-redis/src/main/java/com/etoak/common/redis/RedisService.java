package com.etoak.common.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class RedisService {

    @Autowired
    StringRedisTemplate template;

    public void set(String key, String value, int time, TimeUnit unit) {
        template.opsForValue().set(key, value, time, unit);
    }

    public String get(Object key) {
        return template.opsForValue().get(key);
    }


    /**
     * hash hset
     */
    public void hset(String key, String field, String value) {
        template.opsForHash().put(key, field, value);
    }

    /**
     * hash hgetall
     */
    public Map<String, String> hgetAll(String key) {
        return template.opsForHash().entries(key)
                .entrySet()
                .stream().collect(Collectors.toMap(
                        entry -> entry.getKey().toString(),
                        entry -> entry.getValue().toString()
                ));
    }

    /**
     * hash hdel
     */

    public void hdel(String key, String... fields) {
        template.opsForHash().delete(key, fields);
    }
}
