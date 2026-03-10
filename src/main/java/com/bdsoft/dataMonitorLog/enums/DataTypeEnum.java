package com.bdsoft.dataMonitorLog.enums;

/**
 * 数据类型
 * @ClassName: DataTypeEnum
 * @Author
 * @Date 2022/12/29
 * @Version 1.0
 */
public enum DataTypeEnum {
    XCJCXT("XCJCXT", "出租汽车稽查系统"),
    WLYYCZQCJGFWXT("WLYYCZQCJGFWXT","北京市网络预约出租汽车监管服务系统-执法部分"),
    GDJTZFGLXT("GDJTZFGLXT","轨道交通执法管理平台"),
    YDZHZFGLZXT("YDZHZFGLZXT","移动综合执法管理子系统"),
    ZFXTBAXT("ZFXTBAXT","执法协调办案系统"),
    ZFRYZHGLZXT("ZFRYZHGLZXT","执法人员综合管理子系统");

    /**
     * 代码值
     */
    String code;
    /**
     * 系统名称
     */
    String name;

    DataTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }
}
