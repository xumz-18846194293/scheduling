package com.bdsoft.dataTransformation.document.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfjds;
import org.springframework.stereotype.Service;


public interface IZFwsXzcfjdsZdService extends IService<ZfwsXzcfjds> {
    void setZfwsXzcfjdsZdData();
}
