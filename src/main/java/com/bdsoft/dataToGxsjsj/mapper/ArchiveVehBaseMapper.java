package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehBase;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArchiveVehBaseMapper extends BaseMapper<ArchiveVehBase> {

    /**
     * 推送车辆基本信息到GXSJSJ
     */
    void pushXyClBaseInfo();

    void pushWyClBaseInfo();

    void pushJpClBaseInfo();

    void pushZlClBaseInfo();

    void pushKyClBaseInfo();

    void pushHyClBaseInfo();
}