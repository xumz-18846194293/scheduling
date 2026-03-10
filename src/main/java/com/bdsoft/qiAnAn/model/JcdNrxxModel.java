package com.bdsoft.qiAnAn.model;

import lombok.Data;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.model
 * @Author: lyc
 * @CreateTime: 2023-09-05  16:57
 * @Description: TODO
 * @Version: 1.0
 */
@Data
public class JcdNrxxModel {
    private String checklistId;
    private String checkItemId;
    private String checkItemInfo;
    private String rectifyType;
    private String rectifyLimitTime;
    private String sourceCode;
    private String sourceName;
    private String checkStatus;
}