package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法检查_检查公开信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCGKXX")
public class ZfjcJcgkxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId("ID")
    private Integer id;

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
     * 是否公开
     */
    @TableField("SFGK")
    private String sfgk;

    /**
     * 公开类型
     */
    @TableField("GKLX")
    private String gklx;

    /**
     * 公开开始日期
     */
    @TableField("GKKSRQ")
    private Date gkksrq;

    /**
     * 公开截止日期
     */
    @TableField("GKJZRQ")
    private Date gkjzrq;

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


}
