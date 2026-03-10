package com.bdsoft.dataTransformation.complaint.service;

import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdjQzj;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【ZFXW_TSDJ(执法行为_投诉登记)】的数据库操作Service
* @createDate 2022-11-28 16:08:59
*/
public interface ZfxwTsdjQzjService extends IService<ZfxwTsdjQzj> {

    void setZfxwTsdjbQzj();

    void setZfxwTsdjbQzjEveryDay();
}
