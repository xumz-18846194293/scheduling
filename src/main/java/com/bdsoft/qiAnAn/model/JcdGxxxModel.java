package com.bdsoft.qiAnAn.model;

import lombok.Data;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.model
 * @Author: lyc
 * @CreateTime: 2023-09-04  09:29
 * @Description: 企安安检查单各项信息
 * @Version: 1.0
 */

@Data
public class JcdGxxxModel {
    private String checklistId;
    private String checkItemId;
    private String checkItemInfo;
    private String checkStatus;
    private String sourceCode;
    private String sourceName;
    private String rectifyType;
    private String rectifyLimitTime;

}