package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-03
 */
public interface IZfwsLaspService extends IService<ZfwsLasp> {

    void setZfwsLaspData();
}
