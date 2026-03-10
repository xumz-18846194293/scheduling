package com.bdsoft.hbTicketingData.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.hbTicketingData.entity.*;
import com.bdsoft.hbTicketingData.mapper.PwzhifaDmMapper;
import com.bdsoft.hbTicketingData.mapper.PwzhifaMapper;
import com.bdsoft.hbTicketingData.service.*;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 海博票务数据
 * @date 2024/4/8 19:49
 */
@Service
public class PwzhifaServiceImpl implements PwzhifaService {


    @Resource
    PwzhifaMapper pwzhifaMapper;//源数据mysql连接

    @Resource
    PwzhifaDmMapper pwzhifaDmMapper;//源数据达梦连接

    @Resource
    IPwzhifaAdBillFlowVService iPwzhifaAdBillFlowVService;

    @Resource
    IPwzhifaAdBusStopVService iPwzhifaAdBusStopVService;

    @Resource
    IPwzhifaAdBusVService iPwzhifaAdBusVService;

    @Resource
    IPwzhifaAdCarrierVService iPwzhifaAdCarrierVService;

    @Resource
    IPwzhifaAdPrintBillVService iPwzhifaAdPrintBillVService;

    @Resource
    IPwzhifaAdRoutePriceStopVService iPwzhifaAdRoutePriceStopVService;

    @Resource
    IPwzhifaAdRoutePriceVService iPwzhifaAdRoutePriceVService;

    @Resource
    IPwzhifaAdRouteVService iPwzhifaAdRouteVService;

    @Resource
    IPwzhifaAdScheduleVService iPwzhifaAdScheduleVService;

    @Resource
    IPwzhifaAdSchPlanStopVService iPwzhifaAdSchPlanStopVService;

    @Resource
    IPwzhifaAdSchPlanVService iPwzhifaAdSchPlanVService;

    @Resource
    IPwzhifaAdStationVService iPwzhifaAdStationVService;

    @Resource
    IPwzhifaSaTicketVService iPwzhifaSaTicketVService;

    @Resource
    IPwzhifaSyServDictItemVService iPwzhifaSyServDictItemVService;

    @Resource
    ISysLogService iSysLogService;

    /**
     * @description: 保存海博票务数据
     * 先查询mysql数据条数，然后保存到前置机数据库
     * @author 徐明志
     * @date 2024/4/8 21:36
     * @version 1.0
     */
    @Override
    public void



    getPwzhifaData() {
        Long maxNum = 0L;
        boolean relustboolean = false;
        Console.log(DateUtil.now()+"  ==海博票务数据开始");
        TimeInterval timer = DateUtil.timer();

        //实载率/上座率小时统计
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("id","PWZHIFA_AD_BILL_FLOW_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--实载率/上座率小时统计 目前最大id:  " + maxNum);
        List<PwzhifaAdBillFlowV> pwzhifaAdBillFlowVList = pwzhifaMapper.getzhifa_ad_bill_flow(maxNum);
        Console.log("海博票务数据--实载率/上座率小时统计 更新数据量:  "+pwzhifaAdBillFlowVList.size());
        relustboolean = iPwzhifaAdBillFlowVService.saveBatch(pwzhifaAdBillFlowVList);//保存数据到达梦数据库
        savePwzhifaLog("海博票务数据","实载率/上座率小时统计",pwzhifaAdBillFlowVList.size(),relustboolean);


        //站点信息
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("stop_id","PWZHIFA_AD_BUS_STOP_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--站点信息 目前最大id:  "+maxNum);
        List<PwzhifaAdBusStopV> pwzhifaAdBusStopVList = pwzhifaMapper.getzhifa_ad_bus_stop(maxNum);
        Console.log("海博票务数据--站点信息 更新数据量:  "+pwzhifaAdBusStopVList.size());
        relustboolean = iPwzhifaAdBusStopVService.saveBatch(pwzhifaAdBusStopVList);
        savePwzhifaLog("海博票务数据","站点信息",pwzhifaAdBusStopVList.size(),relustboolean);

        //运营车辆
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("bus_id","PWZHIFA_AD_BUS_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--运营车辆 目前最大id:  "+maxNum);
        List<PwzhifaAdBusV> pwzhifaAdBusVList = pwzhifaMapper.getzhifa_ad_bus(maxNum);
        Console.log("海博票务数据--运营车辆 更新数据量:  "+pwzhifaAdBusVList.size());
        relustboolean = iPwzhifaAdBusVService.saveBatch(pwzhifaAdBusVList);
        savePwzhifaLog("海博票务数据","运营车辆",pwzhifaAdBusVList.size(),relustboolean);

        //运营企业
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("carrier_id","PWZHIFA_AD_CARRIER_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--运营企业 目前最大id:  "+maxNum);
        List<PwzhifaAdCarrierV> pwzhifaAdCarrierVList = pwzhifaMapper.getzhifa_ad_carrier(maxNum);
        Console.log("海博票务数据--运营企业 更新数据量:  "+pwzhifaAdCarrierVList.size());
        relustboolean = iPwzhifaAdCarrierVService.saveBatch(pwzhifaAdCarrierVList);
        savePwzhifaLog("海博票务数据","运营企业",pwzhifaAdCarrierVList.size(),relustboolean);

        //结算单
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("bill_id","PWZHIFA_AD_PRINT_BILL_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--结算单 目前最大id:  "+maxNum);
        List<PwzhifaAdPrintBillV> pwzhifaAdPrintBillVList = pwzhifaMapper.getzhifa_ad_print_bill(maxNum);
        Console.log("海博票务数据--结算单 更新数据量:  "+pwzhifaAdPrintBillVList.size());
        relustboolean = iPwzhifaAdPrintBillVService.saveBatch(pwzhifaAdPrintBillVList);
        savePwzhifaLog("海博票务数据","结算单",pwzhifaAdPrintBillVList.size(),relustboolean);


        //线路票价到站报
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("id","PWZHIFA_AD_ROUTE_PRICE_STOP_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--线路票价到站报 目前最大id:  "+maxNum);
        List<PwzhifaAdRoutePriceStopV> pwzhifaAdRoutePriceStopVList = pwzhifaMapper.getzhifa_ad_route_price_stop(maxNum);
        Console.log("海博票务数据--线路票价到站报 更新数据量:  "+pwzhifaAdRoutePriceStopVList.size());
        relustboolean = iPwzhifaAdRoutePriceStopVService.saveBatch(pwzhifaAdRoutePriceStopVList);
        savePwzhifaLog("海博票务数据","线路票价到站报",pwzhifaAdRoutePriceStopVList.size(),relustboolean);

        //线路票价方案表
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("route_price_id","PWZHIFA_AD_ROUTE_PRICE_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--线路票价方案表 目前最大id:  "+maxNum);
        List<PwzhifaAdRoutePriceV> pwzhifaAdRoutePriceVList = pwzhifaMapper.getzhifa_ad_route_price(maxNum);
        Console.log("海博票务数据--线路票价方案表 更新数据量:  "+pwzhifaAdRoutePriceVList.size());
        relustboolean = iPwzhifaAdRoutePriceVService.saveBatch(pwzhifaAdRoutePriceVList);
        savePwzhifaLog("海博票务数据","线路票价方案表",pwzhifaAdRoutePriceVList.size(),relustboolean);

        //路线
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("route_id","PWZHIFA_AD_ROUTE_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--线路 目前最大id:  "+maxNum);
        List<PwzhifaAdRouteV> pwzhifaAdRouteVList = pwzhifaMapper.getzhifa_ad_route(maxNum);
        Console.log("海博票务数据--路线 更新数据量:  "+pwzhifaAdRouteVList.size());
        relustboolean = iPwzhifaAdRouteVService.saveBatch(pwzhifaAdRouteVList);
        savePwzhifaLog("海博票务数据","路线",pwzhifaAdRouteVList.size(),relustboolean);

        //班次计划表到站
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("id","PWZHIFA_AD_SCH_PLAN_STOP_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--班次计划表到站 目前最大id:  "+maxNum);
        List<PwzhifaAdSchPlanStopV> pwzhifaAdSchPlanStopVList = pwzhifaMapper.getzhifa_ad_sch_plan_stop(maxNum);
        Console.log("海博票务数据--班次计划表到站 更新数据量:  "+pwzhifaAdSchPlanStopVList.size());
        relustboolean = iPwzhifaAdSchPlanStopVService.saveBatch(pwzhifaAdSchPlanStopVList);
        savePwzhifaLog("海博票务数据","班次计划表到站",pwzhifaAdSchPlanStopVList.size(),relustboolean);

        //班次计划表
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("plan_id","PWZHIFA_AD_SCH_PLAN_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--班次计划表 目前最大id:  "+maxNum);
        List<PwzhifaAdSchPlanV> pwzhifaAdSchPlanVList = pwzhifaMapper.getzhifa_ad_sch_plan(maxNum);
        Console.log("海博票务数据--班次计划表 更新数据量:  "+pwzhifaAdSchPlanVList.size());
        relustboolean = iPwzhifaAdSchPlanVService.saveBatch(pwzhifaAdSchPlanVList);
        savePwzhifaLog("海博票务数据","班次计划表",pwzhifaAdSchPlanVList.size(),relustboolean);

        //班次表
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("sch_id","PWZHIFA_AD_SCHEDULE_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--班次表 目前最大id:  "+maxNum);
        List<PwzhifaAdScheduleV> pwzhifaAdScheduleVList = pwzhifaMapper.getzhifa_ad_schedule(maxNum);
        Console.log("海博票务数据--班次表 更新数据量:  "+pwzhifaAdScheduleVList.size());
        relustboolean = iPwzhifaAdScheduleVService.saveBatch(pwzhifaAdScheduleVList);
        savePwzhifaLog("海博票务数据","班次表",pwzhifaAdScheduleVList.size(),relustboolean);

        //售票点
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("id","PWZHIFA_AD_STATION_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--售票点 目前最大id:  "+maxNum);
        List<PwzhifaAdStationV> pwzhifaAdStationVList = pwzhifaMapper.getzhifa_ad_station(maxNum);
        Console.log("海博票务数据--售票点 更新数据量:  "+pwzhifaAdStationVList.size());
        relustboolean = iPwzhifaAdStationVService.saveBatch(pwzhifaAdStationVList);
        savePwzhifaLog("海博票务数据","售票点",pwzhifaAdStationVList.size(),relustboolean);

        //实时售票表
        maxNum = 0L;
        relustboolean = false;
        maxNum = pwzhifaDmMapper.selectMaxNum("ticket_id","PWZHIFA_SA_TICKET_V");
        if(maxNum==null){
            maxNum = 0L;
        }
        Console.log("海博票务数据--实时售票表 目前最大id:  "+maxNum);
        List<PwzhifaSaTicketV> pwzhifaSaTicketVList = pwzhifaMapper.getzhifa_sa_ticket(maxNum);
        Console.log("海博票务数据--实时售票表 更新数据量:  "+pwzhifaSaTicketVList.size());
        relustboolean = iPwzhifaSaTicketVService.saveBatch(pwzhifaSaTicketVList);
        savePwzhifaLog("海博票务数据","实时售票表",pwzhifaSaTicketVList.size(),relustboolean);

        //字典表
        maxNum = 0L;
        relustboolean = false;
        List<PwzhifaSyServDictItemV> pwzhifaSyServDictItemVList = pwzhifaMapper.getzhifa_sy_serv_dict_item();
        Console.log("海博票务数据--字典表 更新数据量:  "+pwzhifaSyServDictItemVList.size());
        iPwzhifaSyServDictItemVService.remove(new QueryWrapper<>());
        relustboolean = iPwzhifaSyServDictItemVService.saveBatch(pwzhifaSyServDictItemVList);
        savePwzhifaLog("海博票务数据","字典表",pwzhifaSyServDictItemVList.size(),relustboolean);

        Console.log(DateUtil.now()+"  ==海博票务数据结束，花费" + timer.intervalSecond()+"秒");;

    }

    /**
     * @description: 海博票务数据保存日志
     * @param InterfaceName 接口名称
     * @param type 具体接口类型
     * @param count 数据条数据
     * @param relustCode 保存状态（成功、失败）
     * @author 徐明志
     * @date 2024/4/8 22:45
     * @version 1.0
     */
    public void savePwzhifaLog(String InterfaceName,String type,Integer count,Boolean relustCode){
        SysLog log = new SysLog();
        log.setInterfaceName(InterfaceName);
        log.setType(type);
        log.setStartTime(new Date());
        log.setDataCount(count);
        if(count == 0){
            log.setContent(InterfaceName + " 无数据");
            log.setCode(ResultEnum.SUCCESS.getCode());
        }else{
            if(relustCode){
                log.setContent(InterfaceName + " 保存成功");
                log.setCode(ResultEnum.SUCCESS.getCode());
            }else{
                log.setContent(InterfaceName + " 保存失败");
                log.setCode(ResultEnum.FAIL.getCode());
            }
        }

        iSysLogService.save(log);
    }
}
