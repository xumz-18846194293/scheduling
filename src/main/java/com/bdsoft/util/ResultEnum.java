package com.bdsoft.util;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ResultEnum.java
 * @createTime 2022年06月01日 17:07:00
 */
public enum ResultEnum {
    SUCCESS("操作成功", 200),
    FAIL("操作失败", 500);

    String message;

    Integer code;

    ResultEnum(String message, Integer code){
        this.message = message;
        this.code = code;
    }

    public Integer getCode(){
        return this.code;
    }
}
