package com.bdsoft.dataTransformation.inspect.service;

import java.util.List;
import java.util.Map;

public interface ITreenodeService {
    List<Map> getTreenodeData();

    List<Map> manualMaintenanceTreenodeData(String staDate, String endDate);
}
