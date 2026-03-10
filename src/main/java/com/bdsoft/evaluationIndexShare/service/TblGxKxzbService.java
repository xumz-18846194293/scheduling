package com.bdsoft.evaluationIndexShare.service;

import com.bdsoft.evaluationIndexShare.entity.TblGxKxzb;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author drh
* @description 针对表【TBL_GX_KXZB(共享四包考核指标表)】的数据库操作Service
* @createDate 2022-11-28
*/
public interface TblGxKxzbService extends IService<TblGxKxzb> {
    /**
     * 批量新增
     * @param list
     */
    void batchInsert(List<TblGxKxzb> list);

    /**
     * 按年份批量删除
     */
    void batchDeleteByNf(Integer year);

    /**
     * 按年份月份批量删除
     */
    void batchDeleteByYf(Integer year, Integer month);
}
