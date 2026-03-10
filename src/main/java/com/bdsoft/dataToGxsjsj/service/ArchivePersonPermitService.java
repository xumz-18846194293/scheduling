package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonPermit;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehPermit;

public interface ArchivePersonPermitService extends IService<ArchivePersonPermit> {
    void pushPeopleLicenseInfo();
}