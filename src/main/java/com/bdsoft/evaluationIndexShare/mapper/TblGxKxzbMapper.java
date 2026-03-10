package com.bdsoft.evaluationIndexShare.mapper;

import com.bdsoft.evaluationIndexShare.entity.TblGxKxzb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author drh
 * @description 针对表【TBL_GX_KXZB(共享四包考核指标表)】的数据库操作Mapper
 * @createDate 2022-11-28
 * @Entity com.bdsoft.evaluationIndexShare.entity.TblGxKxzb
 */
public interface TblGxKxzbMapper extends BaseMapper<TblGxKxzb> {

    /**
     * 批量新增
     */
    void batchInsert(@Param("list") List<TblGxKxzb> list);

    /**
     * 查询需要更新的年度数据
     */
    List<TblGxKxzb> getYearListForInsert(@Param("startYear") String startYear, @Param("endYear") String endYear);

    /**
     * 查询需要更新的月度数据
     */
    List<TblGxKxzb> getMonthListForInsert(@Param("startNY") String startNY, @Param("endNY") String endNY);

    /**
     * 删除指定年份之后的年度数据
     */
    void batchDeleteByNf(@Param("year") Integer year);

    /**
     * 删除指定年份月份之后的月度数据
     */
    void batchDeleteByYf(@Param("year") Integer year, @Param("month") Integer month);

}




