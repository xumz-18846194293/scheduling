package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法检查_检查结论信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCJLXX")
public class ZfjcJcjlxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 系统名称
     */
    @TableField("SYS_NAME")
    private String sysName;

    /**
     * 系统code
     */
    @TableField("SYS_CODE")
    private String sysCode;

    /**
     * 行政检查结果(0-代表不合格，1-代表合格)
     */
    @TableField("XZJCJG")
    private String xzjcjg;

    /**
     * 通过描述
     */
    @TableField("TGMS")
    private String tgms;

    /**
     * 未通过描述
     */
    @TableField("WTGMS")
    private String wtgms;

    /**
     * 行政检查处理措施
     */
    @TableField("XZJCCLCS")
    private String xzjcclcs;

    /**
     * 案件创建时间
     */
    @TableField("CJSJ")
    private String cjsj;

    /**
     * 案件修改时间
     */
    @TableField("XGSJ")
    private String xgsj;

    /**
     * 创建人员
     */
    @TableField("CJRY")
    private String cjry;

    /**
     * 修改人员
     */
    @TableField("XGRJ")
    private String xgrj;

    /**
     * 数据同步时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 主键ID
     */
    @TableField("ID")
    private String id;

    /**
     * 检查案件ID
     */
    @TableId("CASE_ID")
    private String caseId;


}
