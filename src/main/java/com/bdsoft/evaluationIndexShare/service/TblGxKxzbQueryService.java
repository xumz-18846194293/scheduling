package com.bdsoft.evaluationIndexShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.evaluationIndexShare.entity.TblGxKxzb;

import java.util.List;

/**
* @author drh
* @description 针对表【TBL_GX_KXZB(共享四包考核指标表)】的数据库操作Service
* @createDate 2022-11-28
*/
public interface TblGxKxzbQueryService extends IService<TblGxKxzb> {

    /**
     * 查询需要更新的年度数据
     */
    List<TblGxKxzb> getYearListForInsert(String startYear, String endYear);

    /**
     * 查询需要更新的月度数据
     */
    List<TblGxKxzb> getMonthListForInsert(String startNY, String endNY);
}
