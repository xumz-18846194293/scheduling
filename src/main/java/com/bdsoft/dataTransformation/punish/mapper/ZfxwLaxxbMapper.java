package com.bdsoft.dataTransformation.punish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataTransformation.punish.entity.ZfxwLaxxb;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ZfxwLaxxbMapper extends BaseMapper<ZfxwLaxxb> {
    List<Map> getZfxwLaxxb(String Date);

    List<Map> getWycZfxwLaxxb(String Date);

    List<Map> getXxtZfxwLaxxb(String Date);
    //立案信息表轨道系统数据
    List<Map> getGdZfxwLaxxb(String Date);

    void deleteData();

    //处罚质监数据
    List<Map> getXxtZfxwLaxxbZj(String date);

    List<Map> getZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getWycZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getXxtZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getXxtZfxwLaxxbZjWithDate(String startDate, String endDate);

    String getLastUpdateTime();

    int contrastPunsihInfo(String startDate, String endDate);
}
