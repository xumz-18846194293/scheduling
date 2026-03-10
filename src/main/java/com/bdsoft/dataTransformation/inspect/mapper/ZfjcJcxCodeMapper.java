package com.bdsoft.dataTransformation.inspect.mapper;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcxCode;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-28
 */
@Mapper
public interface ZfjcJcxCodeMapper extends BaseMapper<ZfjcJcxCode> {

    void deleteZfjcJcxCodeData();
}
