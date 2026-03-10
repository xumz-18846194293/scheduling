package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 涉案交通工具信息（营运车辆）
 */
@Getter
@Setter
@ToString
public class VehicleConcerned {
    /**
     *类型
     */
    @Alias("TYPE")
    @JSONField(name = "Type", ordinal = 1)
    private String type;

    /**
     *     车辆（挂车）号牌
     */
    @Alias("PLATE_NUMBER")
    @JSONField(name = "PlateNumber", ordinal = 2)
    private String plateNumber;

    /**
     *车牌颜色
     */
    @Alias("PLATE_COLOR")
    @JSONField(name = "PlateColor", ordinal = 3)
    private String plateColor;
}
