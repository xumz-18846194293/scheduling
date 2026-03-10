package com.bdsoft.LawEnforcementInspection.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 二包接入执法人员点位数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-03-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFRY")
public class Zfry implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 执法账号
     */
    @TableField("ZFZH")
    private String zfzh;

    /**
     * 经度
     */
    @TableField("LON")
    private String lon;

    /**
     * 纬度
     */
    @TableField("LAT")
    private String lat;

    /**
     * utc时间
     */
    @TableField("LastUtc")
    private String lastutc;

    /**
     * 是否在线
     */
    @TableField("IsOnline")
    private String isonline;


}
