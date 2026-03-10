package com.bdsoft.dataTransformation.document.mapper;

import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-03
 */
@Mapper
public interface ZfwsJabgMapper extends BaseMapper<ZfwsJabg> {

    void deleteZfwsJabgData();
}
