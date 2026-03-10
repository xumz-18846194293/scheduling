package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;

/**
 * 人员许可信息表
 */
@Data
@TableName("ARCHIVE_PERSON_PERMIT")
public class ArchivePersonPermit implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 身份证号
     */
    private String id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 许可证号
     */
    @TableField("PERMIT_NO")
    private String permitNo;

    /**
     * 许可类型
     */
    private String type;

    /**
     * 许可状态
     */
    @TableField("PERMIT_STATUS")
    private String permitStatus;

    /**
     * 许可有效开始日期
     */
    @TableField("BEGIN_DATE")
    private String beginDate;

    /**
     * 许可有效截止日期
     */
    @TableField("EXPIRATON_DATE")
    private String expiratonDate;

    /**
     * 是否本市
     */
    @TableField("IS_LOCAL")
    private String isLocal;

    /**
     * 许可颁发机构名称
     */
    @TableField("PERMIT_ORG")
    private String permitOrg;
}