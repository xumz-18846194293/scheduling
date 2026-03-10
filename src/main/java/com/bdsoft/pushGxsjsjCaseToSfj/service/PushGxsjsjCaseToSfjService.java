package com.bdsoft.pushGxsjsjCaseToSfj.service;

import com.bdsoft.util.ResultData;

public interface PushGxsjsjCaseToSfjService {
    ResultData pushGxsjsjCaseToSfj(String jckssj) throws InterruptedException;

    ResultData pushGxsjsjErrorCaseToSfj(String jckssj,String erroMsg);

    ResultData pushGxsjsjCaseByCaseId(String dddh);
}
