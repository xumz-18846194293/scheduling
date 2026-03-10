package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-03
 */
public interface IZfwsJabgService extends IService<ZfwsJabg> {
    //入库结案报告相关数据（AP_DEV_JTW_DATA_ANALYSIS）
    void setZfwsJabgData();

    void deleteZfwsJabgData();
}
