package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.document.entity.*;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmblxQt;
import com.bdsoft.dataTransformation.inspect.mapper.FrontMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjlxxService;
import com.bdsoft.dataTransformation.inspect.service.LocationClassifier;
import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;
import com.bdsoft.util.PassageOfTimeUtil;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.regex.Pattern;

@Service
@DS("slave_4")
public class FrontServiceImpl implements FrontService {

    @Resource
    private FrontMapper frontMapper;

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;

    @Resource
    private IZfjcJcjlxxService iZfjcJcjlxxService;

    // ZDID支队 映射 SSQY区县
    private static final Map<String, String> ZD_QX_MAP = ImmutableMap.<String, String>builder()
            .put("150", "东城区")
            .put("156", "西城区")
            .put("162", "朝阳区")
            .put("169", "海淀区")
            .put("176", "丰台区")
            .put("183", "石景山区")
            .put("228", "首都国际机场")
            .put("235", "大兴国际机场")
            .build();
    // DDID大队 映射 SSQY区县
    private static final Map<String, String> DD_QX_MAP = ImmutableMap.<String, String>builder()
            .put("383","大兴区")
            .put("384","房山区")
            .put("385","门头沟区")
            .put("386","昌平区")
            .put("387","延庆区")
            .put("211","通州区")
            .put("212","顺义区")
            .put("213","怀柔区")
            .put("214","密云区")
            .put("215","平谷区")
            .build();
    // HYBM映射
    private static final Map<String, String> HYBM_MAP = ImmutableMap.<String, String>builder()
            .put("XYC", "HXY")
            .put("CZC", "HXY")
            .put("HC_XYC", "FXY")
            .put("HC", "FXY")
            .put("WYC", "HWY")
            .put("HC_WYC", "FWY")
            .put("LYC", "HLY")
            .put("HC_LY", "FLY")
            .put("CTKY", "HKY")
            .put("HC_CTKY", "FKY")
            .put("HY", "HHY")
            .put("HC_HY", "FHY")
            .put("WXP", "HWX")
            .put("HC_WXP", "FWX")
            .put("QX", "HQX")
            .put("HC_QX", "FQX")
            .put("ZL", "HZL")
            .put("HC_ZL", "FZL")
            .put("ZXC", "HZX")
            .put("JDCJSYPX", "HJP")
            .put("SY", "HSL")
            .put("FZX", "FJP")
            .put("HGCAQ", "CSDL")
            .build();
    // HYBM映射HY行业
    private static final Map<String, String> HYBM_HY_MAP = ImmutableMap.<String, String>builder()
            .put("XYC", "巡游车")
            .put("CZC", "巡游车")
            .put("HC_XYC", "非法经营巡游车")
            .put("HC", "非法经营巡游车")
            .put("WYC", "网约车")
            .put("HC_WYC", "非法经营网约车")
            .put("LYC", "旅游车")
            .put("HC_LY", "非法经营旅游车")
            .put("CTKY", "客运及客运站经营")
            .put("HC_CTKY", "非法经营客运及客运站")
            .put("HY", "货运及货运站经营")
            .put("HC_HY", "非法经营货运及货运站")
            .put("WXP", "化学危险品")
            .put("HC_WXP", "非法经营危险品")
            .put("QX", "机动车维修")
            .put("HC_QX", "非法经营机动车维修")
            .put("ZL", "汽车租赁")
            .put("HC_ZL", "非法经营汽车租赁")
            .put("ZXC", "非机动车管理")
            .put("JDCJSYPX", "机动车驾驶员培训")
            .put("SY", "水路运输")
            .put("SFGLGL", "超限运输")
            .put("GLYHZY", "道路养护与服务")
            .put("GJLZGL", "公路产权维护")
            .build();


    //时间偏移
    @Value("${passageOfTime}")
    private Integer minute;

    //时间偏移（检查）
    @Value("${passageOfTimejc}")
    private Integer minutejc;
    @Override
    public List<Map> getJcblryData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getJcblryData(passageOfTimeUtil.passageOfTimeThree(minute));
    }

    @Override
    public List<Map> getzfjcJcnrxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getzfjcJcnrxxData(passageOfTimeUtil.passageOfTimeThree(minute));
    }

    @Override
    public List<Map> getZfjcJcjlxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        String  lastUpdateTime= iZfjcJcjlxxService.getLastUpdateTime();
        return frontMapper.getZfjcJcjlxxData(lastUpdateTime);
    }

    @Override
    public List<Map> getZfjcJcdxxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcdxxxData(passageOfTimeUtil.passageOfTimeThree(minute));
    }

    //执法检查检查模板消息
    @Override
    public List<Map> getZfjcJcmbxxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcmbxxxData(passageOfTimeUtil.passageOfTimeThree(minute));
    }

    //获取执法检查_检查模块代码
    @Override
    public List<Map> getZfjcJcmkCode() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcmkCode(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取执法检查_检查项代码数据
    @Override
    public List<Map> getZfjcJcxCode() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcxCode(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取执法检查_检查内容代码
    @Override
    public List<Map> getzfjcJcnrCodeData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getzfjcJcnrCodeData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取执法检查——检查防疫结果数据
    @Override
    public List<Map> getZfjcFyjcjgData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcFyjcjgData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取执法检查——检查防疫检查代码数据
    @Override
    public List<Map> getZfjcFyjcCodeData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        List<Map> fyjcCodeData = frontMapper.getZfjcFyjcCodeData(passageOfTimeUtil.passageOfTimeThree(minute));
        return fyjcCodeData;
    }
    //获取执法检查——检查公开信息数据
    @Override
    public List<Map> getZfjcJcgkxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcgkxxData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取执法检查——检查轨迹信息数据
    @Override
    public List<Map> getZfjcJcgjxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfjcJcgjxxData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getZfjcJcgjxxData("2023-08-24 12:00:00");
    }
    //获取暂扣车辆支队停车场对应表数据
    @Override
    public List<Map> getTccZkclzdtccdybData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccZkclzdtccdybData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场表信息数据
    @Override
    public List<Map> getTccTccbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccTccbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //停车场案件表
    @Override
    public List<Map> getTccAjb() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccAjb(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //查看停车场——年度预算金额表数据
    @Override
    public List<Map> getTccNdysjebbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccNdysjebbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场相关——车辆出场表数据
    @Override
    public List<Map> getccClccbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getccClccbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场相关——交接单表数据
    @Override
    public List<Map> getTccJjdbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccJjdbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场相关——费用结算表数据
    @Override
    public List<Map> getTccFyjsbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccFyjsbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场相关——车辆入场表数据
    @Override
    public List<Map> getTccClrcbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccClrcbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取停车场相关——押运人员审核表数据
    @Override
    public List<Map> getTccYyryshbData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getTccYyryshbData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取违法行为——违法情形数据
    @Override
    public List<Map> getWfxwWfqxData() {
        return frontMapper.getWfxwWfqxData();
    }
    //获取执法文书——询问笔录数据
    @Override
    public List<Map> getzfwsXwblData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getzfwsXwblData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getzfwsXwblData("2023-06-01 00:00:00");
    }

    @Override
    public List<ZfwsQlgzs> getzfwsQlgzsData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getzfwsQlgzsData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getzfwsQlgzsData("2023-06-01 00:00:00");
    }
    //获取立案信息表数据
    @Override
    public List<ZfxwCfjdxx> getZfxwCfjdxxData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getZfxwCfjdxxData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getZfxwCfjdxxData("2023-06-01 00:00:00");
    }


    //获取前置机行政处罚决定书相关数据
    @Override
    public List<Map> getQzjData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getQzjData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getQzjData("2023-06-01 00:00:00");
    }
    //获取前置机结案报告相关数据
    @Override
    public List<ZfwsJabg> getQzjZfwsJabgData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getQzjZfwsJabgData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getQzjZfwsJabgData("2023-06-01 00:00:00");
    }
    //获取前置机文书相关——立案审批数据
    @Override
    public List<ZfwsLasp> getQzjZfwsLaspData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
//        return frontMapper.getQzjZfwsLaspData("2023-06-01 00:00:00");
        return frontMapper.getQzjZfwsLaspData(passageOfTimeUtil.passageOfTimeThree(minute));
    }
    //获取文书相关——行政处罚缴款书数据
    @Override
    public List<ZfwsFssrjks> getQzjZfwsFssrjksCData() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getQzjZfwsFssrjksCData(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getQzjZfwsFssrjksCData("2023-06-01 00:00:00");
    }
    //获取执法文书——行政处罚送达回证
    @Override
    public List<ZfwsXzcfsdhz> getQzjZfwsXzcfsdhzDate() {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -20).toString();
        return frontMapper.getQzjZfwsXzcfsdhzDate(passageOfTimeUtil.passageOfTimeThree(minute));
//        return frontMapper.getQzjZfwsXzcfsdhzDate("2023-06-01 00:00:00");

    }
    //获取前置机处罚立案信息
    @Override
    public List<Map> getQzjCfData() {
//        Date date = new Date();
//        String Date = DateUtil.format(date, "yyyyMMdd");
//        String Date = DateUtil.offsetMinute(date, -20).toString();
     ;
//        String Date = DateUtil.offsetMinute(date, -20).toString();
//        String Date = "2023-03-30 00:00:00";
        return frontMapper.getQzjCfData(passageOfTimeUtil.passageOfTimeSeven(minute));
//        return frontMapper.getQzjCfData("2023-12-27");

    }

    @Override
    public List<Map> getWfxwWfqx() {
        return frontMapper.getWfxwWfqx();
    }
    //检查单数据LeftJoin执法人员数据
    @Override
    public List<Map> getJcdData(String lastUpdateTime) {
        List<Map> jcdData = frontMapper.getJcdData(lastUpdateTime);
        if (CollectionUtils.isNotEmpty(jcdData)){
            jcdData.parallelStream().forEach( map -> {
                // 映射SSQY
                String zdid = MapUtils.getString(map, "ZDID", "");
                String ddid = MapUtils.getString(map, "DDID", "");
                map.put("SSQY", mapToSsqy(zdid, ddid));
                // 映射SSZDQY
                String jcdd = MapUtils.getString(map, "JCDD", "");
                map.put("SSZDQY", LocationClassifier.classifyLocation(jcdd));
                // 映射HYBM
                String hybm = MapUtils.getString(map, "HYBM", "");
                map.put("HYBM", HYBM_MAP.getOrDefault(hybm, hybm));
                // 映射HY
                map.put("HY", HYBM_HY_MAP.getOrDefault(hybm, MapUtils.getString(map, "HY", "")));
            });
        }
        return jcdData;
    }

    //获取不需要共享经信局的违法行为数据（为了与zfxwLaxxb表各系统数据融合如：老处罚、网约车、新系统、轨道）
    @Override
    public List<Map> getWfxwNotToSgs() {
        return frontMapper.getWfxwNotToSgs();
    }

    //获取WFXW_WFQX_GD表数据（为了与zfxwLaxxb表轨道系统数据融合）
    @Override
    public List<Map> getWfxwWfqxGd() {
        return frontMapper.getWfxwWfqxGd();
    }

    @Override
    public List<Map> manualMaintenanceJcdData(String staDate, String endDate) {
        List<Map> jcdData = frontMapper.manualMaintenanceJcdData(DateUtil.format(DateUtil.parse(staDate),
                "yyyy-MM-dd HH:mm:ss"), DateUtil.format(DateUtil.parse(endDate), "yyyy-MM-dd HH:mm:ss"));
        if (CollectionUtils.isNotEmpty(jcdData)){
            jcdData.parallelStream().forEach( map -> {
                // 映射SSQY
                String zdid = MapUtils.getString(map, "ZDID", "");
                String ddid = MapUtils.getString(map, "DDID", "");
                map.put("SSQY", mapToSsqy(zdid, ddid));
                // 映射SSZDQY
                String jcdd = MapUtils.getString(map, "JCDD", "");
                map.put("SSZDQY", LocationClassifier.classifyLocation(jcdd));
                // 映射HYBM
                String hybm = MapUtils.getString(map, "HYBM", "");
                map.put("HYBM", HYBM_MAP.getOrDefault(hybm, hybm));
                // 映射HY
                map.put("HY", HYBM_HY_MAP.getOrDefault(hybm, MapUtils.getString(map, "HY", "")));
            });
        }
        return jcdData;
    }

    @Override
    public List<Map> getQzjCfData(String lastUpdateTime) {
        Date date = DateUtil.parse(lastUpdateTime);
        String dateTime = DateUtil.format(date, "yyyy-MM-dd");
        return frontMapper.getQzjCfData(dateTime);
    }

    @Override
    public List<Map> getQzjCfData(String startDate, String endDate) {
        return frontMapper.getQzjCfDataWithDate(startDate,endDate);
    }

    @Override
    public int contrastJcjbxx(String startDate, String endDate) {
        return frontMapper.contrastJcjbxx(startDate,endDate);
    }

    @Override
    public int contrastPunsihInfo(String startDate, String endDate) {
        return frontMapper.contrastPunsihInfo(startDate,endDate);
    }


    public static void main(String[] args) {
        Date date = new Date();
        String Date = DateUtil.offsetMinute(date, -20).toString();
        System.out.println(Date);
    }

    @Override
    public List<ZfjcJcmblxQt> getZfjcJcmblxQtData() {
        return frontMapper.getZfjcJcmblxQtData();
    }

    @Override
    public List<String> getBjLAXX(String date) {
        return frontMapper.getBjLAXX(date);
    }

    private String mapToSsqy(String zdid, String ddid) {
        String region = ZD_QX_MAP.getOrDefault(zdid, "");
        if (StringUtils.isEmpty(region)) {
            region = DD_QX_MAP.getOrDefault(ddid, "");
        }
        return region;
    }
}
