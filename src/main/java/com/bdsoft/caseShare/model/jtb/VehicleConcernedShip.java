package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 涉案交通工具信息（营运船舶）
 */
@Getter
@Setter
@ToString
public class VehicleConcernedShip {
    /**
     *类型
     */
    @Alias("TYPE")
    @JSONField(name = "Type", ordinal = 1)
    private String type;

    /**
     *船舶识别号
     */
    @JSONField(name = "IdentificationNo", ordinal = 2)
    @Alias("IDENTIFICATION_NO")
    private String identificationNo;

    /**
     *船舶识别号
     */
    @JSONField(name = "ShipName", ordinal = 3)
    @Alias("SHIP_NAME")
    private String shipName;

    /**
     *船舶MMSI码
     */
    @JSONField(name = "MMSINo", ordinal = 4)
    @Alias("MMSI_NO")
    private String MMSINo;
}
