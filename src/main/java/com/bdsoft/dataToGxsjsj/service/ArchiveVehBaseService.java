package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchiveVehBase;


public interface ArchiveVehBaseService extends IService<ArchiveVehBase> {

    /**
     * 推送车辆基本信息到GXSJSJ
     */
    void pushClBaseInfo();
}