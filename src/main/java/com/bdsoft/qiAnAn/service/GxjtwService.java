package com.bdsoft.qiAnAn.service;

import com.bdsoft.qiAnAn.model.JcdxxModel;

import java.util.List;
import java.util.Map;

public interface GxjtwService {

    List<JcdxxModel> getJcdxx(String startDateStr, String endDateStr);
}
