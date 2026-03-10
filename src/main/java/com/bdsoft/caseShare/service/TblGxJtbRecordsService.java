package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.caseShare.entity.jtb.TblGxJtbRecords;
import com.bdsoft.caseShare.vo.JtbCountVo;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface TblGxJtbRecordsService extends IService<TblGxJtbRecords> {
    /**
     * 不同案件ID的记录条数
     */
    List<JtbCountVo> selectCount(String delFlag, String resFlag, String upFlag, String interfaceTypeCode);

    /**
     * 根据caseid获取未删除的记录
     *
     * @param list
     * @param interfaceTypeCode
     * @return
     */
    List<TblGxJtbRecords> getByIds(List<String> list, String interfaceTypeCode);
}
