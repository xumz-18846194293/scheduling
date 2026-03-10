package com.bdsoft.dataTransformation.punish.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface HjCfjczkspMapper {

    List<Map> getHjCfjczksp(String Date);

    List<Map> getHjCfjczkspWithDate(String startDate, String endDate);
}
