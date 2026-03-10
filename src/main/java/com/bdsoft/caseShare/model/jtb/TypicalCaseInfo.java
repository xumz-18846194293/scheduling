package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 公路治超案件违法事实\典型案件违法事实数据包
 */
@Getter
@Setter
@ToString
public class TypicalCaseInfo {
    /**
     *类型名称
     */
    @Alias("TYPE")
    @JSONField(name = "Type", ordinal = 1)
    private String type;

    /**
     *车辆号牌
     */
    @JSONField(name = "CarNo", ordinal = 2)
    @Alias("CAR_NO")
    private String carNo;

    /**
     *车牌颜色
     */
    @JSONField(name = "CarNoColor", ordinal = 3)
    @Alias("CAR_NO_COLOR")
    private String carNoColor;

    /**
     *车型
     */
    @JSONField(name = "CarType", ordinal = 4)
    @Alias("CAR_TYPE")
    private String carType;

    /**
     *车辆总重
     */
    @JSONField(name = "CarWeight", ordinal = 5)
    @Alias("CAR_WEIGHT")
    private Double carWeight;

    /**
     *超限吨数
     */
    @Alias("OVER_WEIGHT")
    @JSONField(name = "OverWeight", ordinal = 6)
    private Double overWeight;

    /**
     *车辆长
     */
    @Alias("CAR_LEN")
    @JSONField(name = "CarLen", ordinal = 7)
    private Double carLen;

    /**
     *车辆宽
     */
    @JSONField(name = "CarWidth", ordinal = 8)
    @Alias("CAR_WIDTH")
    private Double carWidth;

    /**
     *车辆高
     */
    @JSONField(name = "CarHeight", ordinal = 9)
    @Alias("CAR_HEIGHT")
    private Double carHeight;

    /**
     *	超限运输许可证证号
     */
    @JSONField(name = "NoOfOverLimit", ordinal = 10)
    @Alias("NO_OF_OVER_LIMIT")
    private String noOfOverLimit;

    /**
     *驾驶员姓名
     */
    @JSONField(name = "Driver", ordinal = 11)
    @Alias("DRIVER")
    private String driver;

    /**
     *驾驶员驾驶证号
     */
    @JSONField(name = "DriverLice", ordinal = 12)
    @Alias("DRIVER_LICE")
    private String driverLice;
}
