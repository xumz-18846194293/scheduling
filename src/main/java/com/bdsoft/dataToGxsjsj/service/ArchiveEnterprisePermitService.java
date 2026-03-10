package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterprisePermit;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehBase;


public interface ArchiveEnterprisePermitService extends IService<ArchiveEnterprisePermit> {
    void pushComLicenseInfo();
}