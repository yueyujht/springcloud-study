package com.atguigu.cloud.service.impl;

import com.atguigu.cloud.entities.Pay;
import com.atguigu.cloud.mapper.PayMapper;
import com.atguigu.cloud.service.PayService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayServiceImpl extends ServiceImpl<PayMapper,Pay> implements PayService{
    @Resource
    private PayMapper payMapper;

    @Override
    public int add(Pay pay) {
        return payMapper.insert(pay);
    }

    @Override
    public int delete(Integer id) {
        Pay pay = new Pay();
        pay.setId(id);
        return payMapper.deleteById(pay);
    }

    @Override
    public int update(Pay pay) {
        return payMapper.updateById(pay);
    }

    @Override
    public Pay getPayById(Integer id) {
        Pay pay = getById(id);
        System.out.println(pay);
        return pay;
    }

    @Override
    public List<Pay> getAll() {
        return list();
    }
}
