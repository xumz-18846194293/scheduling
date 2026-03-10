package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 执法行为_处罚决定信息 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
public interface IZfxwCfjdxxService extends IService<ZfxwCfjdxx> {
    //入库立案信息表数据
    void setZfxwCfjdxxData();
}
