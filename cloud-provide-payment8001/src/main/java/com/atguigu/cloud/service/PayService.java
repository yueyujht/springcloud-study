package com.atguigu.cloud.service;

import com.atguigu.cloud.entities.Pay;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PayService extends IService<Pay> {
    public int add(Pay pay);
    public int delete(Integer id);
    public int update(Pay pay);
    public Pay getPayById(Integer id);
    public List<Pay> getAll();
}
