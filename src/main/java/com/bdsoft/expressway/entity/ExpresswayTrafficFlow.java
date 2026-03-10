package com.bdsoft.expressway.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 高速公路车流量客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("EXPRESSWAY_TRAFFIC_FLOW")
public class ExpresswayTrafficFlow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId("ID")
    private String id;

    /**
     * 车辆分类
     */
    @TableField("TYPE")
    private String type;

    /**
     * 车辆数
     */
    @TableField("NUM")
    private String num;

    /**
     * 入库时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;


}
