package com.bdsoft.bigScreenExtract.common.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.common.mapper.DpCommonMapper2;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService2;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author wzk
* @description 针对表【DP_FZJD_NZBB(大屏-法治监督-年指标表)】的数据库操作Service实现
* @createDate 2022-05-31 09:07:06
*/
@Service
@DS("slave_2")
public class DpCommonService2Impl extends ServiceImpl<DpCommonMapper2, DpSyNyzdzbb>
    implements DpCommonService2 {

    @Autowired
    private DpCommonMapper2 dpCommonMapper2;

    @Override
    public void doBeforeInsert() {
        dpCommonMapper2.deletePunishCaseInfo();
        dpCommonMapper2.deletePunishCaseParty();
    }
}




