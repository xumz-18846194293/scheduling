package com.bdsoft.bigScreenExtract.common.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.common.mapper.DpCommonMapper;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author wzk
 * @description 针对表【DP_FZJD_NZBB(大屏-法治监督-年指标表)】的数据库操作Service实现
 * @createDate 2022-05-31 09:07:06
 */
@Service
@DS("slave_1")
public class DpCommonServiceImpl extends ServiceImpl<DpCommonMapper, DpSyNyzdzbb>
        implements DpCommonService {

    @Autowired
    private DpCommonMapper dpCommonMapper;

    @Override
    public void doBeforeInsert() {
//        dpCommonMapper.deletePunishCaseInfo();
//        dpCommonMapper.deletePunishCaseParty();
//        dpCommonMapper.deleteZfjcJcjbxx();
        dpCommonMapper.DELETE_PROC_DP_INIT();
//        dpCommonMapper.extractProc_proc_update_DDFD_NAME_JCD();
    }
}




