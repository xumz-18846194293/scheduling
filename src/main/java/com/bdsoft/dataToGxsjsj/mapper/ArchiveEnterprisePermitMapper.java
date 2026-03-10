package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterprisePermit;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchiveEnterprisePermitMapper extends BaseMapper<ArchiveEnterprisePermit> {
    void pushXyComLicenseInfo();  // 巡游企业许可信息
    void pushWyComLicenseInfo();  // 网约企业许可信息
    void pushHyComLicenseInfo();  // 货运企业许可信息
    void pushKyComLicenseInfo();  // 客运企业许可信息
    void pushZlComLicenseInfo();  // 租赁企业许可信息
    void pushJpComLicenseInfo();  // 驾培企业许可信息
    void pushWxComLicenseInfo();  // 维修企业许可信息
    void pushSyComLicenseInfo();  // 水运企业许可信息
    void pushGdComLicenseInfo();  // 轨道企业许可信息
}