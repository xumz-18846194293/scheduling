package com.bdsoft.dataTransformation.document.service;

import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 执法文书_非税收入缴款书 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
public interface IZfwsFssrjksService extends IService<ZfwsFssrjks> {
    //入库文书相关——行政处罚缴款书数据
    void setZfwsFssrjksCData();

    void deleteZfwsFssrjksCData();
}
