package com.bdsoft.hbase.enums;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ReturnDataError.java
 * @createTime 2022年07月28日 11:01:00
 */
public enum ReturnDataError {

    CREATE_TIME_EMPTY_ERROR(500, "下车时间为必填项"),
    CREATE_TIME_OVER_ERROR(501, "最大只能查询一天时间内的订单");

    int code;

    String msg;

    ReturnDataError(int code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public String getMsg(){
        return this.msg;
    }

    public int getCode(){
        return this.code;
    }
}
