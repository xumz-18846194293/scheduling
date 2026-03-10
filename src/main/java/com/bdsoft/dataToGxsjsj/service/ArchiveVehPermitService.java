package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehPermit;

public interface ArchiveVehPermitService extends IService<ArchiveVehPermit> {

    /**
     * 推送车辆许可信息到GXSJSJ
     */
    void pushClLicenseInfo();
}