package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonCxla;
import com.bdsoft.caseShare.mapper.TblCaseCommonBasicMapper;
import com.bdsoft.caseShare.model.sfj.OneCommonCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;

import java.util.List;

/**
 * @ClassName: TblCaseCommonService
 * @Author
 * @Date 2022/11/2
 * @Version 1.0
 */
public interface TblCaseCommonService extends IService<TblCaseCommonBasic> {
    /**
     * 插入一个完整的一般案件
     */
    void insertOneCommonCase(OneCommonCase one);

    List<OneCommonCase> transformAndFilter(List<PunishCaseCommonInfo> list);

    OneCommonCase transformCommon(PunishCaseCommonInfo one);

    void insertOneCommonCaseLog(OneCommonCase oneCommonCase,String erroMsg);

    void updateHistoryData();
}
