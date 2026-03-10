package com.bdsoft.bigScreenExtract.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;
import org.springframework.stereotype.Repository;

/**
 * @author pc
 * @description 大屏公共mapper
 * @createDate 2022-06-23 15:11:41
 * @Entity com.bdsoft.largescreen.sy.entity.DpSyNyzdzbb
 */
@Repository
public interface DpCommonMapper extends BaseMapper<DpSyNyzdzbb> {

    /**
     * 删除重复的处罚案件数据
     */
    void DELETE_PROC_DP_INIT();

    /**
     * 删除PUNISH_CASE_INFO表重复数据
     */
    void deletePunishCaseInfo();

    /**
     * 删除PUNISH_CASE_PARTY表重复数据
     */
    void deletePunishCaseParty();

    /**
     * 删除ZFJC_JCJBXX表重复数据
     */
    void deleteZfjcJcjbxx();

    /**
     * 更新检查单的大队、分队名称
     */
    void extractProc_proc_update_DDFD_NAME_JCD();
}




