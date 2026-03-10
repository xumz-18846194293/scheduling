package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
public interface IZfjcJcjbxxService extends IService<ZfjcJcjbxx> {
    //检查处罚案件
    List<Map> getJccfajData();

    void setZfjcJcjbxxData();

    //入库司法局检查信息数据
    void setSfjJcxx();

    //手动更新检查基本信息区间数据
    void manualMaintenanceZfjcJcjbxxData(String staDate, String endDate);

    List<Map> manualMaintenanceJccfajData();

    //对比前置机与分析研判库数据量，对不上则跑下当天全量数据
    void contrastJcjbxx();

    void updatebyCaseId(String isQaa, String isShouldQaa, String checklistId);
}
