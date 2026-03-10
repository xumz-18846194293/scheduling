package com.bdsoft.caseShare.model.jtb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JtbWfxwInfoVo {
    /**
     * 交通部-违法行为代码（新编）
     */
    private String jtbWfxwbm;
    /**
     * 交通部-违法行为（新编）
     */
    private String jtbWfxw;
    /**
     * 执法业务领域（必备）
     */
    private String lawArea;

}
