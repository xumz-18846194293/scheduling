package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjlxx;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 执法检查_检查结论信息 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-23
 */
public interface IZfjcJcjlxxService extends IService<ZfjcJcjlxx> {

    void SetZfjcJcjlxxData();

    //获取上次最新入库时间
    String getLastUpdateTime();
}
