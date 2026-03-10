package com.bdsoft.sharedinterface.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.sharedinterface.entity.AfabCzPersonPhoto;
import com.bdsoft.sharedinterface.model.TaxiInformationModel;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 徐明志
 * @since 2022-06-27
 */
@Mapper
public interface AfabCzPersonPhotoMapper extends BaseMapper<AfabCzPersonPhoto> {

    TaxiInformationModel getPhotoById(String idCard);
}
