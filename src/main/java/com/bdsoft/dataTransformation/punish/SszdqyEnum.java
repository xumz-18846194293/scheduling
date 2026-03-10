package com.bdsoft.dataTransformation.punish;

import cn.hutool.core.util.StrUtil;

/**
 * 大屏-所属重点区域枚举类
 */
public enum SszdqyEnum {
    AREA_01("故宫", "故宫"),

    AREA_02("金安桥", "金安桥"),

    AREA_03("大望路", "大望路"),

    AREA_04("草房", "草房"),

    AREA_05("京藏高速", "京藏高速"),

    AREA_06("京哈高速", "京哈高速"),

    AREA_07("京港澳高速", "京港澳高速"),

    AREA_08("北京西站", "北京西站"),

    AREA_09("西二旗", "西二旗"),

    AREA_10("回龙观", "回龙观"),

    AREA_11("青年路", "青年路"),

    AREA_12("西单", "西单"),

    AREA_13("王府井", "王府井"),

    AREA_14("宋家庄", "宋家庄"),

    AREA_15("西直门", "西直门"),

    AREA_16("六里桥", "六里桥");

    /**
     * 重点区域命中关键字
     */
    private String hitName;
    /**
     * 重点区域
     */
    private String showName;

    public String getShowName() {
        return showName;
    }

    SszdqyEnum(String hitName, String showName) {
        this.hitName = hitName;
        this.showName = showName;
    }

    /**
     * 根据地址获取该地点的所属重点区域
     *
     * @param address
     * @return
     */
    public static String getSszdqy(String address) {
        String res = StrUtil.EMPTY;
        if (!StrUtil.isEmptyIfStr(address)) {
            for (SszdqyEnum one : SszdqyEnum.values()) {
                if (address.contains(one.hitName)) {
                    res = one.showName;
                    break;
                }
            }
        }
        return res;
    }
}
