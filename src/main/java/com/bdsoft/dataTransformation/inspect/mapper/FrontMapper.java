package com.bdsoft.dataTransformation.inspect.mapper;

import cn.hutool.core.date.DateTime;
import com.bdsoft.dataTransformation.document.entity.*;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmblxQt;
import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface FrontMapper {
    List<Map> getJcblryData(String Date);

    List<Map> getzfjcJcnrxxData(String Date);

    List<Map> getZfjcJcjlxxData(String Date);

    List<Map> getZfjcJcdxxxData(String Date);

    List<Map> getZfjcJcmbxxxData(String Date);
    //获取执法检查_检查模块代码
    List<Map> getZfjcJcmkCode(String Date);
    //获取执法检查_检查项代码数据
    List<Map> getZfjcJcxCode(String Date);
    //获取执法检查_检查内容代码
    List<Map> getzfjcJcnrCodeData(String Date);
    //获取执法检查——检查防疫结果数据
    List<Map> getZfjcFyjcjgData(String Date);
    //获取执法检查——检查防疫检查代码数据
    List<Map> getZfjcFyjcCodeData(String Date);
    //获取执法检查——检查公开信息数据
    List<Map> getZfjcJcgkxxData(String Date);
    //获取执法检查——检查轨迹信息数据
    List<Map> getZfjcJcgjxxData(String Date);
    //获取暂扣车辆支队停车场对应表数据
    List<Map> getTccZkclzdtccdybData(String Date);
    //获取停车场表信息数据
    List<Map> getTccTccbData(String Date);
    //停车场案件表
    List<Map> getTccAjb(String Date);
    //查看停车场——年度预算金额表数据
    List<Map> getTccNdysjebbData(String Date);
    //获取停车场相关——车辆出场表数据
    List<Map> getccClccbData(String Date);
    //获取停车场相关——交接单表数据
    List<Map> getTccJjdbData(String Date);
    //获取停车场相关——费用结算表数据
    List<Map> getTccFyjsbData(String Date);
    //获取停车场相关——车辆入场表数据
    List<Map> getTccClrcbData(String Date);
    //获取停车场相关——押运人员审核表数据
    List<Map> getTccYyryshbData(String Date);
    //获取违法行为——违法情形数据
    List<Map> getWfxwWfqxData();
    //获取执法文书——询问笔录数据
    List<Map> getzfwsXwblData(String Date);
    //获取执法文书——权利告知书数据
    List<ZfwsQlgzs> getzfwsQlgzsData(String Date);
    //获取立案信息表数据
    List<ZfxwCfjdxx> getZfxwCfjdxxData(String Date);
    //获取前置机行政处罚决定书相关数据
    List<Map> getQzjData(String Date);
    //获取前置机结案报告相关数据
    List<ZfwsJabg> getQzjZfwsJabgData(String Date);
    //获取前置机文书相关——立案审批数据
    List<ZfwsLasp> getQzjZfwsLaspData(String Date);
    //获取文书相关——行政处罚缴款书数据
    List<ZfwsFssrjks> getQzjZfwsFssrjksCData(String Date);
    //获取执法文书——行政处罚送达回证
    List<ZfwsXzcfsdhz> getQzjZfwsXzcfsdhzDate(String Date);
    //获取前置机处罚立案信息
    List<Map> getQzjCfData(String Date);

    List<Map> getWfxwWfqx();
    //检查单数据LeftJoin执法人员数据
    List<Map> getJcdData(String Date);
    //获取不需要共享经信局的违法行为数据（为了与zfxwLaxxb表各系统数据融合如：老处罚、网约车、新系统、轨道）
    List<Map> getWfxwNotToSgs();
    //获取WFXW_WFQX_GD表数据（为了与zfxwLaxxb表轨道系统数据融合）
    List<Map> getWfxwWfqxGd();
    List<Map> manualMaintenanceJcdData(String starDate, String endDate);

    List<Map> getQzjCfDataWithDate(String startDate, String endDate);


    int contrastJcjbxx(String startDate, String endDate);

    int contrastPunsihInfo(String startDate, String endDate);

    List<ZfjcJcmblxQt> getZfjcJcmblxQtData();

    List<String> getBjLAXX(String date);
}
