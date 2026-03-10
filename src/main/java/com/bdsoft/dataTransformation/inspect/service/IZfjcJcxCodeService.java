package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcxCode;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-28
 */
public interface IZfjcJcxCodeService extends IService<ZfjcJcxCode> {

    void setZfjcJcxCode();

    void deleteZfjcJcxCodeData();
}
