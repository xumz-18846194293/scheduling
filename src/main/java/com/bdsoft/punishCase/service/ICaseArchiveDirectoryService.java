package com.bdsoft.punishCase.service;

import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 案件归档目录 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */

public interface ICaseArchiveDirectoryService extends IService<CaseArchiveDirectory> {

    void setCaseArchiveDirectory();

    void manualAllDataSyc();
}
