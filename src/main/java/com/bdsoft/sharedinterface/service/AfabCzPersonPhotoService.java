package com.bdsoft.sharedinterface.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.sharedinterface.entity.AfabCzPersonPhoto;
import com.bdsoft.util.ResultData;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 徐明志
 * @since 2022-06-27
 */
public interface AfabCzPersonPhotoService extends IService<AfabCzPersonPhoto> {

    ResultData getPhotoById(String idCard);
}
