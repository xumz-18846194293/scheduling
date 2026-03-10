package com.bdsoft.dataTransformation.codeTable.service;

import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.entity.YsjCzYh;

import java.util.List;
import java.util.Map;

public interface IOldPunishService {
    //获取执法要素——执法情形数据
    List<Wfqx> getTleisYwsjCfyjxmData();
    //获取执法要素——违法行为数据
    List<WfXWS> getWfxwData();
    //获取处罚信息暂扣车辆数据
    List<TleisMviewParkCar1> getTleisMviewParkCar1Data();

    List<YsjCzYh> getYsjCzYhData();
    //获取老处罚行政处罚决定书相关数据
    List<Map> getLcfData();
    //获取老处罚结案报告相关数据
    List<ZfwsJabg> getLcfZfwsJabgData();
    //获取老处罚文书相关——立案审批数据
    List<ZfwsLasp> getLcfZfwsLaspData();
    //获取老处罚文书相关——行政处罚缴款书数据
    List<ZfwsFssrjks> getLcfZfwsFssrjksCData();
    //获取老处罚执法文书——行政处罚送达回证
    List<ZfwsXzcfsdhz> getLcfZfwsXzcfsdhzDate();
    //获取老处罚案件信息
    List<Map> getAjxx();

    List<Map> getZkxg();

    List<Map> getLcfCfData();

    List<Map> getWfxw();

    List<Map> getLcfCfData(String startDate, String endDate);

    List<Map> getLcfCfData(String lastUpTime);
}
