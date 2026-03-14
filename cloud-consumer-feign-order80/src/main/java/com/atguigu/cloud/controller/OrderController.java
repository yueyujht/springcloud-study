package com.atguigu.cloud.controller;

import cn.hutool.core.date.DateTime;
import com.atguigu.cloud.apis.PayFeignApi;
import com.atguigu.cloud.dto.PayDTO;
import com.atguigu.cloud.resp.ResultData;
import com.atguigu.cloud.resp.ReturnCodeEnum;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@Slf4j
public class OrderController {
    @Resource
    private PayFeignApi payFeignApi;

    @PostMapping("/feign/pay/add")
    public ResultData addOrder(@RequestBody PayDTO payDTO){
        return payFeignApi.addPay(payDTO);
    }

    @GetMapping("/feign/pay/get/{id}")
    public ResultData getPayInfo(@PathVariable("id") Integer id){
        try{
            log.info("开始时间：" + DateTime.now());
            return payFeignApi.getPayInfo(id);
        }catch (Exception e){
            log.info("结束时间：" + DateTime.now());
            e.printStackTrace();
            return ResultData.fail(ReturnCodeEnum.RC500.getCode(), e.getMessage());
        }

    }
    @GetMapping("/feign/pay/getInfo")
    public String getInstanceInfo(){
        return payFeignApi.getInstanceInfo();
    }

    @GetMapping("/order/circuit/getInfo/{id}")
    @CircuitBreaker(name = "cloud-payment-service",fallbackMethod = "fallbackMethod1")
    public String getCircuitInfo(@PathVariable("id") Integer id){
        return payFeignApi.getCircuitInfo(id);
    }

    @GetMapping("/order/bulkhead1/getInfo/{id}")
    @Bulkhead(name = "cloud-payment-service",fallbackMethod = "fallbackMethod1",type = Bulkhead.Type.SEMAPHORE)
    public String getBulkheadInfo1(@PathVariable("id") Integer id){
        return payFeignApi.getBulkheadtInfo(id);
    }

    @GetMapping("/order/bulkhead2/getInfo/{id}")
    @Bulkhead(name = "cloud-payment-service",fallbackMethod = "fallbackMethod",type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<String> getBulkheadInfo2(@PathVariable("id") Integer id){
        return CompletableFuture.supplyAsync(() -> payFeignApi.getBulkheadtInfo(id));
    }

    public String fallbackMethod1(Integer id,Throwable e){
//        return "服务出现故障，触发熔断降级，请稍后重试！";
        return "服务繁忙，触发隔离，请稍后重试！";
    }

    public CompletableFuture<String> fallbackMethod2(Integer id,Throwable e){
        return CompletableFuture.supplyAsync(() -> "服务繁忙，触发隔离，请稍后重试！");
    }
}
