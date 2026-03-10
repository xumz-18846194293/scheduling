package com.bdsoft.overrunTransport.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 长途客运报班表
 * </p>
 *
 * @author 徐明志
 * @since 2022-05-10
 */
@Data
public class OverrunTransportModel implements Serializable {
    /**
     * 许可证编号
     */
    private String txzh;

    /**
     * 有效范围
     */
    private String yxfw;

    /**
     * 通行日期开始时间
     */
    private Date txstarttime;

    /**
     * 有效期结束日期
     */
    private Date txfinishtime;

    /**
     * 通行次数
     */
    private String txcs;

    /**
     * 承运单位
     */
    private String proposer;

    /**
     * 车牌号
     */
    private String carnumber;

    /**
     * 车辆类型
     */
    private String cartype;

    /**
     * 货物名称
     */
    private String goodsname;

    /**
     * 货物质量（吨）
     */
    private Double goodsweight;

    /**
     * 整备质量（吨）
     */
    private Double deadweight;

    /**
     * 车货总质量（吨）
     */
    private Double load;

    /**
     * 车货总体外廓尺寸（米）长
     */
    private Double load_length;

    /**
     * 车货总体外廓尺寸（米）宽
     */
    private Double load_width;

    /**
     * 车货总体外廓尺寸（米）高
     */
    private Double load_height;

    /**
     * 轴荷分布
     */
    private String wheelbase;

    /**
     * 通行路线
     */
    private String txlx;

    /**
     * 备注
     */
    private String bz;

    /**
     * 签发人
     */
    private String certificatepeople;

    /**
     * 发证单位
     */
    private String fzdw;

    /**
     * 发证日期
     */
    private String certificatetime;

    /**
     * 通行证
     */
    private String passcheck;

    /**
     * 护送方案
     */
    private List<escort_schemoe> escort_schemoe;

    /**
     * 事项类型
     */
    private String businesstype;

    /**
     * 事项等级
     */
    private String businessgrade;

    /**
     * 办结时间
     */
    private Date end_time;

    @Data
    public class escort_schemoe{
        String file_id;//文件id
        String file_name;//文件名称
        String file_type;//文件类型
    }
}
