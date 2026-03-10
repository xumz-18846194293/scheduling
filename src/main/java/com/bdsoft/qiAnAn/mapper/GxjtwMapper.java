package com.bdsoft.qiAnAn.mapper;

import com.bdsoft.qiAnAn.model.JcdxxModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface GxjtwMapper {
    List<JcdxxModel> getJcdxx(String starDate,String endDate);
}
