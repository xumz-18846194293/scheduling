package com.bdsoft.dataTransformation.complaint.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.addressTranslation.entity.JhptTsjb8;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Administrator
* @description 针对表【ZFXW_TSDJ(执法行为_投诉登记)】的数据库操作Service
* @createDate 2022-11-28 19:27:51
*/
@DS("slave_1")
public interface ZfxwTsdjService extends IService<ZfxwTsdj> {

    void deleteAndSaveData(List<ZfxwTsdj> tsdjList);

    void deleteAndSaveDataOld(List<ZfxwTsdj> zfxwTsdjList);

    List<JhptTsjb8> getZfxwTsdj();
}
