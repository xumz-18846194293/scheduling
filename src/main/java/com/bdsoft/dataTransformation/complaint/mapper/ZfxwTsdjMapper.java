package com.bdsoft.dataTransformation.complaint.mapper;

import com.bdsoft.addressTranslation.entity.JhptTsjb8;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Administrator
* @description 针对表【ZFXW_TSDJ(执法行为_投诉登记)】的数据库操作Mapper
* @createDate 2022-11-28 19:27:51
* @Entity com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj
*/
public interface ZfxwTsdjMapper extends BaseMapper<ZfxwTsdj> {

    List<JhptTsjb8> getZfxwTsdj();
}




