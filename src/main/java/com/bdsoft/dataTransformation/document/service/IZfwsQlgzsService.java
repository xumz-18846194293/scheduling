package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsQlgzs;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
public interface IZfwsQlgzsService extends IService<ZfwsQlgzs> {
    //入库执法文书——权利告知书数据
    void setZfwsQlgzsData();
}
