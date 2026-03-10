package com.bdsoft.dataToGxsjsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehPermit;
import org.springframework.stereotype.Repository;

@Repository
public interface ArchiveVehPermitMapper extends BaseMapper<ArchiveVehPermit> {
    void pushXyClLicenseInfo();  // 巡游车许可信息
    void pushWyClLicenseInfo();  // 网约车许可信息
    void pushHyClLicenseInfo();  // 货运车许可信息
    void pushKyClLicenseInfo();  // 客运车许可信息
    void pushZlClLicenseInfo();  // 租赁车许可信息
    void pushJpClLicenseInfo();  // 驾培车许可信息
    void pushGjClLicenseInfo();  // 公交车许可信息
    void pushWxClLicenseInfo();  // 维修企业许可信息
}