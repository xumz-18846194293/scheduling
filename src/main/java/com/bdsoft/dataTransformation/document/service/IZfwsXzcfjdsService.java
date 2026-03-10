package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfjds;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
public interface IZfwsXzcfjdsService extends IService<ZfwsXzcfjds> {
    //融合老处罚+前置机数据入达梦库
    void setZfwsXzcfjdsData();
}
