package com.bdsoft.dataTransformation.codeTable.service;

import com.bdsoft.dataTransformation.codeTable.entity.WfxwWfqx;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
public interface IWfxwWfqxService extends IService<WfxwWfqx> {
    //入库违法行为——违法情形数据
    void setWfxwWfqxData();

    void delWfxwWfqxData();

    List<Map> getWfxwWfqx();
}
