package com.lab.controller;

import com.lab.common.Result;
import com.lab.service.TestService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Resource
    private TestService testService;

    @GetMapping("/info")
    public Result<String> getSystemInfo() {
        String info = testService.getSystemInfo();
        return Result.success(info);
    }

    @GetMapping("/redis")
    public Result<String> testRedis() {
        String result = testService.testRedisConnection();
        return Result.success(result);
    }

    @GetMapping("/hello")
    public Result<Map<String, Object>> hello(@RequestParam(value = "name", defaultValue = "访客") String name) {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "你好, " + name + "! 欢迎使用实验室管理系统");
        data.put("timestamp", System.currentTimeMillis());
        data.put("status", "success");
        return Result.success(data);
    }

    @PostMapping("/echo")
    public Result<Map<String, Object>> echo(@RequestBody Map<String, Object> params) {
        Map<String, Object> data = new HashMap<>();
        data.put("received", params);
        data.put("message", "数据已成功接收并返回");
        data.put("timestamp", System.currentTimeMillis());
        return Result.success(data);
    }
}
