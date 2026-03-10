package com.bdsoft.administrationMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 行政许可信用公示信息、路政行政许可数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-07
 */
@Data
public class XzxkxygsxxLzxzxksjModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 行政相对人名称
     */
    @Alias("XK_XDR_MC")
    private String xkXdrMc;

    /**
     * 行政相对人类别
     */
    @Alias("XK_XDR_LB")
    private String xkXdrLb;

    /**
     * 行政相对人代码_1(统一社会信用代码)
     */
    @Alias("XK_XDR_SHXYM")
    private String xkXdrShxym;

    /**
     * 行政相对人代码_2 (工商注册号)
     */
    @Alias("XK_XDR_GSZC")
    private String xkXdrGszc;

    /**
     * 行政相对人代码_3(组织机构代码)
     */
    @Alias("XK_XDR_ZZJG")
    private String xkXdrZzjg;

    /**
     * 行政相对人代码_4(税务登记号)
     */
    @Alias("XK_XDR_SWDJ")
    private String xkXdrSwdj;

    /**
     * 法定代表人
     */
    @Alias("XK_FRDB")
    private String xkFrdb;

    /**
     * 行政许可决定文书号
     */
    @Alias("XK_WSH")
    private String xkWsh;

    /**
     * 许可内容
     */
    @Alias("XK_NR")
    private String xkNr;

    /**
     * 许可决定日期
     */
    @Alias("XK_JDRQ")
    private String xkJdrq;

    /**
     * 许可机关
     */
    @Alias("XK_XKJG")
    private String xkXkjg;

    /**
     * 备注
     */
    @Alias("BZ")
    private String bz;

    /**
     * 证件号码
     */
    @Alias("XK_XDR_ZJHM")
    private String xkXdrZjhm;

    /**
     * 许可类别
     */
    @Alias("XK_XKLB")
    private String xkXklb;

    /**
     * 许可证书名称
     */
    @Alias("XK_XKZS")
    private String xkXkzs;

    /**
     * 许可编号
     */
    @Alias("XK_XKBH")
    private String xkXkbh;

    /**
     * 许可机关统一社会信用代码
     */
    @Alias("XK_XKJGDM")
    private String xkXkjgdm;

    /**
     * 当前状态
     */
    @Alias("XK_ZT")
    private String xkZt;

    /**
     * 数据来源单位
     */
    @Alias("XK_LYDW")
    private String xkLydw;

    /**
     * 数据来源单位统一社会信用代码
     */
    @Alias("XK_LYDWDM")
    private String xkLydwdm;

    /**
     * 有效期自
     */
    @Alias("XK_YXQZ")
    private String xkYxqz;

    /**
     * 有效期至
     */
    @Alias("XK_YXQZI")
    private String xkYxqzi;

    /**
     * 法定代表人证件类型
     */
    @Alias("XK_FR_ZJLX")
    private String xkFrZjlx;

    /**
     * 法定代表人证件号码
     */
    @Alias("XK_FR_ZJHM")
    private String xkFrZjhm;

    /**
     * 证件类型
     */
    @Alias("XK_XDR_ZJLX")
    private String xkXdrZjlx;

    /**
     * 行政许可决定文书名称
     */
    @Alias("XK_XKWS")
    private String xkXkws;

    /**
     * 行政相对人代码_5(事业单位证书号)
     */
    @Alias("XK_XDR_SYDW")
    private String xkXdrSydw;

    /**
     * 行政相对人代码_6(社会组织登记证号)
     */
    @Alias("XK_XDR_SHZZ")
    private String xkXdrShzz;

    /**
     * 数据入库时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;

    /**
     * 原始主键
     */
    @Alias("YBZJ")
    private String ybzj;

    /**
     * 删除标记;0：有效，1：删除
     */
    @Alias("IS_DEL")
    private String isDel;


}
