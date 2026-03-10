package com.bdsoft.dataTransformation.punish.mapper;

import org.apache.ibatis.annotations.Mapper;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface DsrDataMapper {

    List<Map> getDsr(String date);
}
