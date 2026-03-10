package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchiveEnterpriseBase;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehBase;


public interface ArchiveEnterpriseBaseService extends IService<ArchiveEnterpriseBase> {
    void pushComBaseInfo();
}