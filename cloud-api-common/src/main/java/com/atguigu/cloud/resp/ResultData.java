package com.atguigu.cloud.resp;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ResultData<T> {
    // 状态码
    private String code;
    // 描述
    private String message;
    // 返回的数据
    private T data;
    // 相应的时间
    private long timestamp;

    public ResultData() {
        this.timestamp = System.currentTimeMillis();
    }

    // 响应成功调用
    public static <T> ResultData<T> success(T data){
        ResultData<T> resultData = new ResultData<T>();
        resultData.setCode(ReturnCodeEnum.RC200.getCode());
        resultData.setMessage(ReturnCodeEnum.RC200.getMessage());
        resultData.setData(data);
        return resultData;
    }

    // 响应失败调用
    public static <T> ResultData<T> fail(String code,String message){
        ResultData<T> resultData = new ResultData<T>();
        resultData.setCode(code);
        resultData.setMessage(message);
        resultData.setData(null);
        return resultData;
    }
}
