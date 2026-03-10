package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsXwbl;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
public interface IZfwsXwblService extends IService<ZfwsXwbl> {
    //入库执法文书——询问笔录数据
    void setzfwsXwblData();

    void delZfwsXwblData();
}
