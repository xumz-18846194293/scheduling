package com.bdsoft.dataTransformation.document.mapper;

import com.bdsoft.dataTransformation.document.entity.ZfwsXwbl;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
public interface ZfwsXwblMapper extends BaseMapper<ZfwsXwbl> {

    void delZfwsXwblData(String Date);
}
