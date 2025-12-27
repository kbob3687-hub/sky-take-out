package com.sky.test;

import com.sky.mapper.DishFlavorMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class SpringDateRedisTest {
    @Autowired
    private DishFlavorMapper dishFlavorMapper;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    public void test() {
        System.out.println(redisTemplate);
    }
}
