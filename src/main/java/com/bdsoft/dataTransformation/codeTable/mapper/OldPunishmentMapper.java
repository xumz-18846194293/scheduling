package com.bdsoft.dataTransformation.codeTable.mapper;

import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OldPunishmentMapper {
    //获取执法要素——执法情形数据
    List<Wfqx> getTleisYwsjCfyjxmData();
    //获取执法要素——违法行为数据
    List<WfXWS> getWfxwData();
    //获取处罚信息暂扣车辆数据
    List<TleisMviewParkCar1> getTleisMviewParkCar1Data(String Date);

    List<YsjCzYh> getYsjCzYhData();
    //获取老处罚行政处罚决定书相关数据
    List<Map> getLcfData(String Date);
    //获取老处罚结案报告相关数据
    List<ZfwsJabg> getLcfZfwsJabgData(String Date);
    //获取老处罚文书相关——立案审批数据
    List<ZfwsLasp> getLcfZfwsLaspData(String Date);
    //获取老处罚文书相关——行政处罚缴款书数据
    List<ZfwsFssrjks> getLcfZfwsFssrjksCData(String Date);
    //获取老处罚执法文书——行政处罚送达回证
    List<ZfwsXzcfsdhz> getLcfZfwsXzcfsdhzDate(String Date);
    //获取老处罚案件信息
    List<Map> getAjxx();

    List<Map> getZkxg();

    List<Map> getLcfCfData(String Date);

    List<Map> getWfxw();

    List<Map> getLcfCfDataWithDate(String startDate, String endDate);
}
