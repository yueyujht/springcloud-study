package com.atguigu.cloud.apis;

import com.atguigu.cloud.dto.PayDTO;
import com.atguigu.cloud.resp.ResultData;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("cloud-payment-service")
public interface PayFeignApi {
    @PostMapping("/pay/add")
    public ResultData addPay(@RequestBody PayDTO payDTO);

    @GetMapping("/pay/get/{id}")
    public ResultData getPayInfo(@PathVariable("id") Integer id);

    @GetMapping("pay/getinfo")
    public String getInstanceInfo();

    @GetMapping("pay/circuit/get/{id}")
    public String getCircuitInfo(@PathVariable("id") Integer id);

    @GetMapping("pay/bulkhead/get/{id}")
    public String getBulkheadtInfo(@PathVariable("id") Integer id);
}
