package com.atguigu.cloud.controller;

import com.atguigu.cloud.dto.PayDTO;
import com.atguigu.cloud.resp.ResultData;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@Slf4j
public class OrderController {
    //public static final String pay_URl = "http://localhost:8001";
    public static final String pay_URl = "http://cloud-payment-service";
    @Resource
    private RestTemplate restTemplate;

    @GetMapping("/consumer/pay/add")
    public ResultData addOrder(@RequestBody PayDTO payDTO){
        return restTemplate.postForObject(pay_URl+"/pay/add",payDTO,ResultData.class);
    }

    @DeleteMapping("/consumer/pay/del/{id}")
    public ResultData deleteOrder(@PathVariable("id") Integer id){
        return restTemplate.postForObject(pay_URl+"/pay/del/{id}",id,ResultData.class);
    }

    @PutMapping("/consumer/pay/update")
    public ResultData updateOrder(@RequestBody PayDTO payDTO){
        return restTemplate.postForObject(pay_URl+"/pay/update",payDTO,ResultData.class);
    }

    @GetMapping("/consumer/pay/get/{id}")
    public ResultData getPayInfo(@PathVariable("id") Integer id){
        return restTemplate.getForObject(pay_URl+"/pay/get/{id}",ResultData.class,id);
    }

    // 获取服务列表
    @Resource
    private DiscoveryClient discoveryClient;
    @GetMapping("/getServiceInstance")
    public void getInstanceList(){
        List<ServiceInstance> instances = discoveryClient.getInstances("cloud-payment-service");
        for (ServiceInstance instance : instances) {
            log.info("id:" + instance.getInstanceId());
            log.info("addr:" + instance.getHost() + instance.getPort());
        }
    }

    // 测试负载均衡
    @GetMapping("/consumer/pay/getinfo")
    public String getInfo(){
        return restTemplate.getForObject(pay_URl+"/pay/getinfo",String.class);
    }
}
