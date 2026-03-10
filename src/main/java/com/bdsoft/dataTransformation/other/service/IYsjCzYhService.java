package com.bdsoft.dataTransformation.other.service;

import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
public interface IYsjCzYhService extends IService<YsjCzYh> {

    void setYsjCzYhData();

    void deleteYsjCzYhData();
}
