package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterpriseBase;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchiveEnterpriseBaseMapper extends BaseMapper<ArchiveEnterpriseBase> {
    void pushXyComBaseInfo();  // 巡游企业
    void pushWyComBaseInfo();  // 网约企业
    void pushHyComBaseInfo();  // 货运企业
    void pushKyComBaseInfo();  // 客运企业
    void pushZlComBaseInfo();  // 租赁企业
    void pushJpComBaseInfo();  // 驾培企业
    void pushWxComBaseInfo();  // 维修企业
    void pushSyComBaseInfo();  // 水运企业
    void pushGdComBaseInfo();  // 轨道企业
}