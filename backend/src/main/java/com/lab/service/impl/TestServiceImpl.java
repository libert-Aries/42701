package com.lab.service.impl;

import com.lab.service.TestService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class TestServiceImpl implements TestService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public String getSystemInfo() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "实验室管理系统运行中 - 当前时间: " + now.format(formatter);
    }

    @Override
    public String testRedisConnection() {
        try {
            String testKey = "test:connection";
            String testValue = "Redis连接测试成功";
            redisTemplate.opsForValue().set(testKey, testValue);
            Object result = redisTemplate.opsForValue().get(testKey);
            redisTemplate.delete(testKey);
            return result != null ? result.toString() : "Redis连接测试失败";
        } catch (Exception e) {
            return "Redis连接测试失败: " + e.getMessage();
        }
    }
}
