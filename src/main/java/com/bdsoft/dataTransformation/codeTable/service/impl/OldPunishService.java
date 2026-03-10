package com.bdsoft.dataTransformation.codeTable.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.codeTable.mapper.OldPunishmentMapper;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import com.bdsoft.util.PassageOfTimeUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave_3")
public class OldPunishService implements IOldPunishService {

//    @Resource
//    private OldPunishmentMapper oldPunishmentMapper;
//
//    @Resource
//    private PassageOfTimeUtil passageOfTimeUtil;
//
//    //时间便宜
//    @Value("${passageOfTime}")
//    private Integer minute;

    //获取执法要素——执法情形数据
    @Override
    public List<Wfqx> getTleisYwsjCfyjxmData() {
//        return oldPunishmentMapper.getTleisYwsjCfyjxmData();
        return new ArrayList<>();
    }
    //获取执法要素——违法行为数据
    @Override
    public List<WfXWS> getWfxwData() {
//        return oldPunishmentMapper.getWfxwData();
        return new ArrayList<>();
    }
    //获取处罚信息暂扣车辆数据
    @Override
    public List<TleisMviewParkCar1> getTleisMviewParkCar1Data() {
//        return oldPunishmentMapper.getTleisMviewParkCar1Data(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }

    @Override
    public List<YsjCzYh> getYsjCzYhData() {
//        return oldPunishmentMapper.getYsjCzYhData();
        return new ArrayList<>();
    }
    //获取老处罚行政处罚决定书相关数据
    @Override
    public List<Map> getLcfData() {
//        return oldPunishmentMapper.getLcfData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }
    //获取老处罚结案报告相关数据
    @Override
    public List<ZfwsJabg> getLcfZfwsJabgData() {
//        return oldPunishmentMapper.getLcfZfwsJabgData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }



    //获取老处罚文书相关——立案审批数据
    @Override
    public List<ZfwsLasp> getLcfZfwsLaspData() {
//        return oldPunishmentMapper.getLcfZfwsLaspData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }
    //获取老处罚文书相关——行政处罚缴款书数据
    @Override
    public List<ZfwsFssrjks> getLcfZfwsFssrjksCData() {
//        return oldPunishmentMapper.getLcfZfwsFssrjksCData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }

    @Override
    public List<ZfwsXzcfsdhz> getLcfZfwsXzcfsdhzDate() {
//        return oldPunishmentMapper.getLcfZfwsXzcfsdhzDate(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }
    //获取老处罚案件信息
    @Override
    public List<Map> getAjxx() {
//        return oldPunishmentMapper.getAjxx();
        return new ArrayList<>();
    }

    @Override
    public List<Map> getZkxg() {
//        return oldPunishmentMapper.getZkxg();
        return new ArrayList<>();
    }

    @Override
    public List<Map> getLcfCfData() {
//        return oldPunishmentMapper.getLcfCfData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }

    @Override
    public List<Map> getWfxw() {
//        return oldPunishmentMapper.getWfxw();
        return new ArrayList<>();
    }

    @Override
    public List<Map> getLcfCfData(String startDate, String endDate) {
//        return oldPunishmentMapper.getLcfCfDataWithDate(startDate.replaceAll("-","")+"0000",endDate.replaceAll("-","")+"0000");
        return new ArrayList<>();
    }

    @Override
    public List<Map> getLcfCfData(String lastUpTime) {
//        return oldPunishmentMapper.getLcfCfData(passageOfTimeUtil.passageOfTimeFour(minute));
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        String date = "2024-01-05";
        System.out.println(date.replaceAll("-","")+"0000");
    }
}
