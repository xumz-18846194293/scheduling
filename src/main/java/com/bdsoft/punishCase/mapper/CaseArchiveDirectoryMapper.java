package com.bdsoft.punishCase.mapper;

import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 案件归档目录 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
public interface CaseArchiveDirectoryMapper extends BaseMapper<CaseArchiveDirectory> {

    /**
     * 删除已经存在记录
     * @param list
     */
    void removeExists(@Param("list") List<CaseArchiveDirectory> list);
}
