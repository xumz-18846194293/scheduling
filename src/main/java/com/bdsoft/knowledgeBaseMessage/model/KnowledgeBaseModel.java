package com.bdsoft.knowledgeBaseMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 知识库信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
public class KnowledgeBaseModel {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 知识类型
     */
    @Alias("KNOWLEDGE_TYPE")
    private String knowledgeType;

    /**
     * 行业类型
     */
    @Alias("INDUSTRY_TYPE")
    private String industryType;

    /**
     * 标题
     */
    @Alias("TITLE")
    private String title;

    /**
     * 内容
     */
    @Alias("CONTENT")
    private String content;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
