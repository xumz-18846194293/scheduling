package com.bdsoft.qiAnAn.mapper;

import com.bdsoft.qiAnAn.model.GxyhzgModel;
import com.bdsoft.qiAnAn.model.JcdGxxxModel;
import com.bdsoft.qiAnAn.model.JcdNrxxModel;

import java.util.List;
import java.util.Map;

public interface GxsjsjMapper {

    List<JcdGxxxModel> getJcdGxxx(String Date);

    List<GxyhzgModel> getJcdGxyhzgxx(String Date);

    List<JcdNrxxModel> getjcdNrxx(String strDate,String endDate);

    List<Map> getJcjlxx(String strDate,String endDate);

    List<JcdNrxxModel> getaaaa();
}
