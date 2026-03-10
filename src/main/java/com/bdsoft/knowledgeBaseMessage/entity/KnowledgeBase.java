package com.bdsoft.knowledgeBaseMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 知识库信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("KNOWLEDGE_BASE")
public class KnowledgeBase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 知识类型
     */
    @TableField("KNOWLEDGE_TYPE")
    private String knowledgeType;

    /**
     * 行业类型
     */
    @TableField("INDUSTRY_TYPE")
    private String industryType;

    /**
     * 标题
     */
    @TableField("TITLE")
    private String title;

    /**
     * 内容
     */
    @TableField("CONTENT")
    private String content;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;


}
