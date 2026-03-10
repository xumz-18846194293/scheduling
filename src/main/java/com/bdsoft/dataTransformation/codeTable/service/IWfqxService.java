package com.bdsoft.dataTransformation.codeTable.service;

import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
public interface IWfqxService extends IService<Wfqx> {
    //入库执法要素——执法情形数据
    void setTleisYwsjCfyjxmData();

    void deleteTleisYwsjCfyjxmData();
}
