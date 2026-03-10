package com.bdsoft.administrativeLicense.mapper;

import com.bdsoft.administrativeLicense.entity.AdministrativeLicenseApplication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.administrativeLicense.model.JsonModel;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 路政行政许可申请书 Mapper 接口
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
public interface AdministrativeLicenseApplicationMapper extends BaseMapper<AdministrativeLicenseApplication> {

    void setJson(@Param("uuid") String uuid, @Param("json")String json, @Param("createDate") Date createDate);

    List<JsonModel> getJson();

    void updateStatus(List ids);
}
