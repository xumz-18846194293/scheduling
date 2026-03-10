package com.bdsoft.qiAnAn.model;

import lombok.Data;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.model
 * @Author: lyc
 * @CreateTime: 2023-09-04  10:06
 * @Description: 更新隐患整改接口
 * @Version: 1.0
 */

@Data
public class GxyhzgModel {
    //系统中检查单关联id
    private String checklistId;
    //推送方系统中检查项id
    private String checkItemId;
    //系统名称代码
    private String sourceCode;
    //系统名称
    private String sourceName;
    //责令整改结果
    private String rectifyStatus;
}