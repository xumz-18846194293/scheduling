package com.bdsoft.caseShare.model.common;

import lombok.Data;

/**
 * 更新失败通用vo
 * @author pc
 */
@Data
public class UpdateErrorVo {
    /**
     * 校验ID
     */
    private String caseId;

    /**
     * 校验ID
     */
    private String message;


}
