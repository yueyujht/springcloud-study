package com.atguigu.cloud.controller;

import cn.hutool.core.bean.BeanUtil;
import com.atguigu.cloud.dto.PayDTO;
import com.atguigu.cloud.entities.Pay;
import com.atguigu.cloud.resp.ResultData;
import com.atguigu.cloud.service.PayService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@Tag(name = "支付为服务模块",description = "支付CRUD")
public class PayController {
    @Resource
    private PayService payService;

    @Operation(summary = "新增Pay")
    @PostMapping("pay/add")
    public ResultData<String> addPay(@RequestBody Pay pay){
        log.info("支付信息:" + pay);
        payService.add(pay);
        return ResultData.success("成功插入支付记录");
    }

    @Operation(summary = "删除Pay")
    @DeleteMapping("pay/del/{id}")
    public ResultData<String> deletePay(@PathVariable("id") Integer id){
        log.info("删除支付记录id:" + id);
        payService.delete(id);
        return ResultData.success("成功删除id为" + id + "的记录");
    }

    @Operation(summary = "修改Pay")
    @PutMapping("pay/update")
    public ResultData<String> updatePay(@RequestBody PayDTO payDTO){
        log.info("payDTO:" + payDTO);
        payService.update(BeanUtil.copyProperties(payDTO,Pay.class));
        return ResultData.success("成功修改记录");
    }

    @Operation(summary = "查询Pay")
    @GetMapping("pay/get/{id}")
    public ResultData<Pay> getById(@PathVariable("id") Integer id) throws InterruptedException {
        log.info("id:" + id);
        Thread.sleep(62000);
        Pay pay = payService.getPayById(id);
        return ResultData.success(pay);
    }

    @Operation(summary = "查询全部Pay")
    @GetMapping("pay/getAll")
    public ResultData<List<Pay>> getAll(){
        List<Pay> payList = payService.getAll();
        return ResultData.success(payList);
    }

    @Value("${server.port}")
    private String port;
    @GetMapping("pay/getinfo")
    public String getInfo(@Value("${yueyu.info}") String info){
        return "info:" + info + "port:" + port;
    }
}
