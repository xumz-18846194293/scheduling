package com.bdsoft.dataTransformation.document.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;

public interface IZfwsJabgZdService extends IService<ZfwsJabg> {
    void setZfwsJabgZdData();

    void deleteZfwsJabgZdData();
}
