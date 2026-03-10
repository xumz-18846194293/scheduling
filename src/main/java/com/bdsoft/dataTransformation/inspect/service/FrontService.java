package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.document.entity.*;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmblxQt;
import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;

import java.util.List;
import java.util.Map;

public interface FrontService {
    List<Map> getJcblryData();

    List<Map> getzfjcJcnrxxData();

    List<Map> getZfjcJcjlxxData();

    List<Map> getZfjcJcdxxxData();

    List<Map> getZfjcJcmbxxxData();

    //获取执法检查_检查模块代码
    List<Map> getZfjcJcmkCode();
    //获取执法检查_检查项代码数据
    List<Map> getZfjcJcxCode();
    //获取执法检查_检查内容代码
    List<Map> getzfjcJcnrCodeData();
    //获取执法检查——检查防疫结果数据
    List<Map> getZfjcFyjcjgData();
    //获取执法检查——检查防疫检查代码数据
    List<Map> getZfjcFyjcCodeData();
    //获取执法检查——检查公开信息数据
    List<Map> getZfjcJcgkxxData();
    //获取执法检查——检查轨迹信息数据
    List<Map> getZfjcJcgjxxData();

    //停车场相关信息开始
    //获取暂扣车辆支队停车场对应表数据
    List<Map> getTccZkclzdtccdybData();
    //获取停车场表信息数据
    List<Map> getTccTccbData();
    //停车场案件表
    List<Map> getTccAjb();
    //查看停车场——年度预算金额表数据
    List<Map> getTccNdysjebbData();
    //获取停车场相关——车辆出场表数据
    List<Map> getccClccbData();
    //获取停车场相关——交接单表数据
    List<Map> getTccJjdbData();
    //获取停车场相关——费用结算表数据
    List<Map> getTccFyjsbData();
    //获取停车场相关——车辆入场表数据
    List<Map> getTccClrcbData();
    //获取停车场相关——押运人员审核表数据
    List<Map> getTccYyryshbData();
    //获取违法行为——违法情形数据
    List<Map> getWfxwWfqxData();
    //获取执法文书——询问笔录数据
    List<Map> getzfwsXwblData();
    //获取执法文书——权利告知书数据
    List<ZfwsQlgzs> getzfwsQlgzsData();
    //获取立案信息表数据
    List<ZfxwCfjdxx> getZfxwCfjdxxData();
    //获取前置机行政处罚决定书相关数据
    List<Map> getQzjData();
    //获取前置机结案报告相关数据
    List<ZfwsJabg> getQzjZfwsJabgData();
    //获取前置机文书相关——立案审批数据
    List<ZfwsLasp> getQzjZfwsLaspData();
    //获取文书相关——行政处罚缴款书数据
    List<ZfwsFssrjks> getQzjZfwsFssrjksCData();
    //获取执法文书——行政处罚送达回证
    List<ZfwsXzcfsdhz> getQzjZfwsXzcfsdhzDate();
    //获取前置机处罚立案信息
    List<Map> getQzjCfData();

    List<Map> getWfxwWfqx();
    //检查单数据LeftJoin执法人员数据
    List<Map> getJcdData(String lastUpdateTime);

    //获取不需要共享经信局的违法行为数据（为了与zfxwLaxxb表各系统数据融合如：老处罚、网约车、新系统、轨道）
    List<Map> getWfxwNotToSgs();
    //获取WFXW_WFQX_GD表数据（为了与zfxwLaxxb表轨道系统数据融合）
    List<Map> getWfxwWfqxGd();

    List<Map> manualMaintenanceJcdData(String staDate, String endDate);

    List<Map> getQzjCfData(String date);

    List<Map> getQzjCfData(String startDate, String endDate);


    int contrastJcjbxx(String startDate, String endDate);

    int contrastPunsihInfo(String startDate, String endDate);
    //自定义检查单模板
    List<ZfjcJcmblxQt> getZfjcJcmblxQtData();

    List<String> getBjLAXX(String s);
}
