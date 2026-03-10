package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcnrCode;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-28
 */
public interface IZfjcJcnrCodeService extends IService<ZfjcJcnrCode> {
    //入库执法检查_检查内容代码数据
    void setzfjcJcnrCodeData();

    void deleteZfjcJcnrCode();
}
