package com.bdsoft.util;

import lombok.Data;

/**
 * @program: zfDataAnalysis
 * @description: 统一返回结果
 * @author: gyq
 * @create: 2022-03-21 17:19
 **/
@Data
public class ResultData {

    private int code; //状态码
    private String message; //信息
    private Object data; //数据

    public ResultData(Object data){
        this.code = ResultEnum.SUCCESS.code;
        this.message = ResultEnum.SUCCESS.message;
        this.data = data;
    }

    public ResultData(Object data,String message){
        this.code = ResultEnum.SUCCESS.code;
        this.message = message;
        this.data = data;
    }

    public ResultData ResultErroData(Object data,String message){
        this.code = ResultEnum.FAIL.code;
        this.message = message;
        this.data = data;
        return this;
    }

    public ResultData ResultErroData(String message){
        this.code = ResultEnum.FAIL.code;
        this.message = message;
        this.data = data;
        return this;
    }

    public ResultData(){
        this.code = ResultEnum.SUCCESS.code;
    }
    public ResultData(ResultEnum resultEnum){
        this.message = resultEnum.message;
        this.code = resultEnum.code;
    }

    public ResultData setMessage(String message){
        this.message = message;
        return this;
    }
}