package com.bdsoft.dataTransformation.inspect.mapper;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcFyjcCode;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@Mapper
public interface ZfjcFyjcCodeMapper extends BaseMapper<ZfjcFyjcCode> {

    void deleteZfjcFyjcCodeData(String Date);
}
