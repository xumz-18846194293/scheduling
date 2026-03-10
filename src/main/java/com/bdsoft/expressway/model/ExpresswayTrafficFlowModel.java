package com.bdsoft.expressway.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 高速公路车流量客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
public class ExpresswayTrafficFlowModel implements Serializable {


    /**
     * ID
     */
    @Alias("ID")
    private String id;

    /**
     * 车辆分类
     */
    @Alias("TYPE")
    private String type;

    /**
     * 车辆数
     */
    @Alias("NUM")
    private String num;

    /**
     * 入库时间
     */
    @Alias("CREATE_DATE")
    private Date createDate;


}
