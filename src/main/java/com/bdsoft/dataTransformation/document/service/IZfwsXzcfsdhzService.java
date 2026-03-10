package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
public interface IZfwsXzcfsdhzService extends IService<ZfwsXzcfsdhz> {
    //入库执法文书——行政处罚送达回证
    void setZfwsXzcfsdhzData();
}
