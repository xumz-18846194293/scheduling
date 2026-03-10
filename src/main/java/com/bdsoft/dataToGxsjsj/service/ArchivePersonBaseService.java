package com.bdsoft.dataToGxsjsj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataToGxsjsj.entity.ArchivePersonBase;


public interface ArchivePersonBaseService extends IService<ArchivePersonBase> {
    void pushPeopleBaseInfo();
}