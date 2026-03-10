package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcFyjcCode;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
public interface IZfjcFyjcCodeService extends IService<ZfjcFyjcCode> {

    void setZfjcFyjcCodeData();

    void deleteZfjcFyjcCodeData();
}
