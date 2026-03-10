package com.bdsoft.TravelMass.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 北京市旅行社基本信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRAVEL_BASIC_CASE")
public class TravelBasicCase implements Serializable {

    private static final long serialVersionUID = 1L;



    @TableId("XKZH")
    private String xkzh;

    @TableField("LXSMC")
    private String lxsmc;

    @TableField("GSDH")
    private String gsdh;

    @TableField("CZ")
    private String cz;

    @TableField("ZHUSUO")
    private String zhusuo;

    @TableField("YOUBIAN")
    private String youbian;

    @TableField("CZR")
    private String czr;

    @TableField("XKWH")
    private String xkwh;

    @TableField("CREATE_DATE")
    private Date createDate;


}
