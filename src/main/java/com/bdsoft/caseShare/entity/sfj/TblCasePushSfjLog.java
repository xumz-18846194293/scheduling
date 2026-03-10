package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 推送司法局日志记录
 * @date 2025/3/3 20:07
 */
@TableName(value ="TBL_CASE_PUSH_SFJ_LOG")
@Data
public class TblCasePushSfjLog {

    private String uuid;

    private String caseId;

    private String errorType;

    private Date createdTime;


}
