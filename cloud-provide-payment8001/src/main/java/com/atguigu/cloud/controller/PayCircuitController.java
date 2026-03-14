package com.atguigu.cloud.controller;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@Slf4j
public class PayCircuitController {

    @GetMapping("/pay/circuit/get/{id}")
    public String getCircuitInfo(@PathVariable("id") Integer id) throws InterruptedException {
        log.info("正在测试服务熔断、服务降级");
        if(id == -4) throw new RuntimeException("出现系统错误");
        if(id == 9999) Thread.sleep(3000);
        return "服务调用成功，本次流水号：" + UUID.randomUUID().toString();
    }

    @GetMapping("/pay/bulkhead/get/{id}")
    public String getBulkheadInfo(@PathVariable("id") Integer id) throws InterruptedException {
        log.info("正在测试服务隔离");
        if(id == -4) throw new RuntimeException("出现系统错误");
        if(id == 9999) Thread.sleep(3000);
        return "服务调用成功，本次流水号：" + UUID.randomUUID().toString();
    }
}
