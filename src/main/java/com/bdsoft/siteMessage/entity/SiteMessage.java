package com.bdsoft.siteMessage.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 站点信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SITE_MESSAGE")
public class SiteMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 站点标识
     */
    @TableId("SITE_ID")
    private String siteId;

    /**
     * 站点代码
     */
    @TableField("SITE_CODE")
    private String siteCode;

    /**
     * 站点名称
     */
    @TableField("SITE_NAME")
    private String siteName;

    /**
     * 代码分类
     */
    @TableField("SITE_TYPE")
    private String siteType;

    /**
     * 行政区划代码
     */
    @TableField("DIST_CODE")
    private String distCode;

    /**
     * 路线标识
     */
    @TableField("ROAD_ID")
    private String roadId;

    /**
     * 机构标识
     */
    @TableField("ORG_ID")
    private String orgId;

    /**
     * 站点图片
     */
    @TableField("SITE_IMG")
    private String siteImg;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;


}
