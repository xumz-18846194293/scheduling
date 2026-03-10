package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmkCode;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-28
 */
public interface IZfjcJcmkCodeService extends IService<ZfjcJcmkCode> {

    //入库获取执法检查_检查模块代码数据
    void setZfjcJcmkCod();

    void deleteZfjcJcmkCodeData();
}
