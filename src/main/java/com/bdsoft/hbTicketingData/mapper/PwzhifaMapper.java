package com.bdsoft.hbTicketingData.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.hbTicketingData.entity.*;

import java.util.List;

/**
 * <p>
 *  Mapper 源数据mysql连接
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
@DS("slave_hb_pw")
public interface PwzhifaMapper extends BaseMapper {

    List<PwzhifaAdBillFlowV> getzhifa_ad_bill_flow(Long maxNum);

    List<PwzhifaAdBusStopV> getzhifa_ad_bus_stop(Long maxNum);

    List<PwzhifaSaTicketV> getzhifa_sa_ticket(Long maxNum);

    List<PwzhifaAdBusV> getzhifa_ad_bus(Long maxNum);

    List<PwzhifaAdCarrierV> getzhifa_ad_carrier(Long maxNum);

    List<PwzhifaAdPrintBillV> getzhifa_ad_print_bill(Long maxNum);

    List<PwzhifaAdRoutePriceStopV> getzhifa_ad_route_price_stop(Long maxNum);

    List<PwzhifaAdRoutePriceV> getzhifa_ad_route_price(Long maxNum);

    List<PwzhifaAdRouteV> getzhifa_ad_route(Long maxNum);

    List<PwzhifaAdSchPlanStopV> getzhifa_ad_sch_plan_stop(Long maxNum);

    List<PwzhifaAdSchPlanV> getzhifa_ad_sch_plan(Long maxNum);

    List<PwzhifaAdScheduleV> getzhifa_ad_schedule(Long maxNum);

    List<PwzhifaAdStationV> getzhifa_ad_station(Long maxNum);

    List<PwzhifaSyServDictItemV> getzhifa_sy_serv_dict_item();
}
