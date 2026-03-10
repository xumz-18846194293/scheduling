package com.bdsoft.administrationMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 行政许可信用公示信息、路政行政许可数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("XZXKXYGSXX_LZXZXKSJ")
public class XzxkxygsxxLzxzxksj implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 行政相对人名称
     */
    @TableField("XK_XDR_MC")
    private String xkXdrMc;

    /**
     * 行政相对人类别
     */
    @TableField("XK_XDR_LB")
    private String xkXdrLb;

    /**
     * 行政相对人代码_1(统一社会信用代码)
     */
    @TableField("XK_XDR_SHXYM")
    private String xkXdrShxym;

    /**
     * 行政相对人代码_2 (工商注册号)
     */
    @TableField("XK_XDR_GSZC")
    private String xkXdrGszc;

    /**
     * 行政相对人代码_3(组织机构代码)
     */
    @TableField("XK_XDR_ZZJG")
    private String xkXdrZzjg;

    /**
     * 行政相对人代码_4(税务登记号)
     */
    @TableField("XK_XDR_SWDJ")
    private String xkXdrSwdj;

    /**
     * 法定代表人
     */
    @TableField("XK_FRDB")
    private String xkFrdb;

    /**
     * 行政许可决定文书号
     */
    @TableField("XK_WSH")
    private String xkWsh;

    /**
     * 许可内容
     */
    @TableField("XK_NR")
    private String xkNr;

    /**
     * 许可决定日期
     */
    @TableField("XK_JDRQ")
    private Date xkJdrq;

    /**
     * 许可机关
     */
    @TableField("XK_XKJG")
    private String xkXkjg;

    /**
     * 备注
     */
    @TableField("BZ")
    private String bz;

    /**
     * 证件号码
     */
    @TableField("XK_XDR_ZJHM")
    private String xkXdrZjhm;

    /**
     * 许可类别
     */
    @TableField("XK_XKLB")
    private String xkXklb;

    /**
     * 许可证书名称
     */
    @TableField("XK_XKZS")
    private String xkXkzs;

    /**
     * 许可编号
     */
    @TableField("XK_XKBH")
    private String xkXkbh;

    /**
     * 许可机关统一社会信用代码
     */
    @TableField("XK_XKJGDM")
    private String xkXkjgdm;

    /**
     * 当前状态
     */
    @TableField("XK_ZT")
    private String xkZt;

    /**
     * 数据来源单位
     */
    @TableField("XK_LYDW")
    private String xkLydw;

    /**
     * 数据来源单位统一社会信用代码
     */
    @TableField("XK_LYDWDM")
    private String xkLydwdm;

    /**
     * 有效期自
     */
    @TableField("XK_YXQZ")
    private Date xkYxqz;

    /**
     * 有效期至
     */
    @TableField("XK_YXQZI")
    private Date xkYxqzi;

    /**
     * 法定代表人证件类型
     */
    @TableField("XK_FR_ZJLX")
    private String xkFrZjlx;

    /**
     * 法定代表人证件号码
     */
    @TableField("XK_FR_ZJHM")
    private String xkFrZjhm;

    /**
     * 证件类型
     */
    @TableField("XK_XDR_ZJLX")
    private String xkXdrZjlx;

    /**
     * 行政许可决定文书名称
     */
    @TableField("XK_XKWS")
    private String xkXkws;

    /**
     * 行政相对人代码_5(事业单位证书号)
     */
    @TableField("XK_XDR_SYDW")
    private String xkXdrSydw;

    /**
     * 行政相对人代码_6(社会组织登记证号)
     */
    @TableField("XK_XDR_SHZZ")
    private String xkXdrShzz;

    /**
     * 数据入库时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 原始主键
     */
    @TableField("YBZJ")
    private String ybzj;

    /**
     * 删除标记;0：有效，1：删除
     */
    @TableField("IS_DEL")
    private String isDel;


}
