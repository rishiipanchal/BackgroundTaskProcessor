package com.rishi.taskqueue.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisQueueService {

    private final StringRedisTemplate redisTemplate;
    private static final String QUEUE_NAME = "task_queue";

    public RedisQueueService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void pushTask(String taskJson) {
        redisTemplate.opsForList().rightPush(QUEUE_NAME, taskJson);
    }

    public String popTask() {
        return redisTemplate.opsForList().leftPop(QUEUE_NAME);
    }
}