package com.bdsoft.dataTransformation.inspect.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TreenodeMapper {
    List<Map> getTreenodeData();
}
