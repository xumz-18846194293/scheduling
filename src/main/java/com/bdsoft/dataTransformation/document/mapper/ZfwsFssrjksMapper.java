package com.bdsoft.dataTransformation.document.mapper;

import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 执法文书_非税收入缴款书 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
public interface ZfwsFssrjksMapper extends BaseMapper<ZfwsFssrjks> {

    void deleteZfwsFssrjksCData();
}
