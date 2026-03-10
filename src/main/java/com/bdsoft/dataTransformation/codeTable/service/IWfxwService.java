package com.bdsoft.dataTransformation.codeTable.service;

import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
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
public interface IWfxwService extends IService<WfXWS> {

    void setWfxwData();

    void deleteWfxwData();

}
