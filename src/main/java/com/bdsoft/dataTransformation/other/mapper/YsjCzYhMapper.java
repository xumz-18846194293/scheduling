package com.bdsoft.dataTransformation.other.mapper;

import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@Mapper
public interface YsjCzYhMapper extends BaseMapper<YsjCzYh> {

    void deleteYsjCzYhData();
}
