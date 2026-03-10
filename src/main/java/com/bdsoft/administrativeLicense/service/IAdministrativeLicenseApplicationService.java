package com.bdsoft.administrativeLicense.service;

import com.bdsoft.administrativeLicense.entity.AdministrativeLicenseApplication;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 路政行政许可申请书 服务类
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
public interface IAdministrativeLicenseApplicationService extends IService<AdministrativeLicenseApplication> {

    void setAdministrativeLicenseApplication(String json);

    void setJson(String json);

    void getJson();

    void updateAdministrativeLicenseApplication();
}
