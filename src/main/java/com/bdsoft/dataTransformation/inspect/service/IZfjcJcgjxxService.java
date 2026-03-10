package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcgjxx;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 执法检查_检查轨迹信息 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
public interface IZfjcJcgjxxService extends IService<ZfjcJcgjxx> {
    //入库执法检查——检查轨迹信息数据
    void setZfjcJcgjxxData();
}
