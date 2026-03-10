package com.bdsoft.siteMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 站点信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
public class SiteMessageModel {


    /**
     * 站点标识
     */
    @Alias("SITE_ID")
    private String siteId;

    /**
     * 站点代码
     */
    @Alias("SITE_CODE")
    private String siteCode;

    /**
     * 站点名称
     */
    @Alias("SITE_NAME")
    private String siteName;

    /**
     * 代码分类
     */
    @Alias("SITE_TYPE")
    private String siteType;

    /**
     * 行政区划代码
     */
    @Alias("DIST_CODE")
    private String distCode;

    /**
     * 路线标识
     */
    @Alias("ROAD_ID")
    private String roadId;

    /**
     * 机构标识
     */
    @Alias("ORG_ID")
    private String orgId;

    /**
     * 站点图片
     */
    @Alias("SITE_IMG")
    private String siteImg;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
