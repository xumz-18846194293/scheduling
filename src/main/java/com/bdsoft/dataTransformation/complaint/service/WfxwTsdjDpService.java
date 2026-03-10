package com.bdsoft.dataTransformation.complaint.service;

import com.bdsoft.dataTransformation.complaint.entity.WfxwTsdjDp;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【WFXW_TSDJ_DP】的数据库操作Service
* @createDate 2022-11-28 14:23:36
*/
public interface WfxwTsdjDpService extends IService<WfxwTsdjDp> {

    void setWfxwTsdjb();

    void setWfxwTsdjbEveryDay();
}
