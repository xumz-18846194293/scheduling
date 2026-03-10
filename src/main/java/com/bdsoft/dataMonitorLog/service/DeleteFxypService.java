package com.bdsoft.dataMonitorLog.service;

import java.util.List;

public interface DeleteFxypService {

    void deleteData(String tableName, String idColumn, List<String> list);
}
