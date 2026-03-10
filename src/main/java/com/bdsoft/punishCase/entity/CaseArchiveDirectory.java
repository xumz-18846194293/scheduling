package com.bdsoft.punishCase.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 案件归档目录
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("CASE_ARCHIVE_DIRECTORY")
public class CaseArchiveDirectory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    /**
     * 文书使用ID
     */
    @TableField("DOC_USE_ID")
    private String docUseId;

    /**
     * 文书编号
     */
    @TableField("DOC_CODE")
    private String docCode;

    /**
     * 文书号
     */
    @TableField("DOC_NO")
    private String docNo;

    /**
     * 顺序号
     */
    @TableField("ORDER_INDEX")
    private Integer orderIndex;

    /**
     * 责任者
     */
    @TableField("AUTHOR")
    private String author;

    /**
     * 题名
     */
    @TableField("DOCUMENT_NAME")
    private String documentName;

    /**
     * 印刷号
     */
    @TableField("PRINT_NUM")
    private String printNum;

    /**
     * 制作日期
     */
    @TableField("MAKE_DATE")
    private Date makeDate;

    /**
     * 页号
     */
    @TableField("PAGE_NUM")
    private Integer pageNum;

    /**
     * 备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 创建人
     */
    @TableField("CREATE_BY")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 更新人
     */
    @TableField("UPDATE_BY")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 附件路径
     */
    @TableField("FILE_PATH")
    private String filePath;

    /**
     * 目录范围
     */
    @TableField("SHOW_PAGE_RANGE_NUM")
    private String showPageRangeNum;

    @TableField("DOC_STATUS")
    private String docStatus;

    @TableField("ORDER_NUM")
    private String orderNum;

    @TableField("ARCHIVE_TYPE")
    private String archiveType;


}
