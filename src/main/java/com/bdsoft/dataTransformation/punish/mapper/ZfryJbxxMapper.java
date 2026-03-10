package com.bdsoft.dataTransformation.punish.mapper;

import com.bdsoft.dataTransformation.punish.entity.ZfryJbxx;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法人员信息表 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Mapper
public interface ZfryJbxxMapper extends BaseMapper<ZfryJbxx> {

    List<Map> getZfryJbxxData();

    List<Map> getTest();
}
