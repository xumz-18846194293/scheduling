package com.bdsoft.dataMonitorLog.enums;

/**
 * 各个定时任务的频率
 * @ClassName: DataMonitorEnum
 * @Author drh
 * @Date 2022/12/19
 * @Version 1.0
 */
public enum DataMonitorEnum {
    //外部接入数据程序监测内容
    GET_HAZARDOUS_CHEMICAL_ORDER("获取电子订单接口",1,"com.bdsoft.commissionTransport.controller"),
    SET_HAZARDOUS_CHEMICAL_ORDER("导入电子订单接口",1,"com.bdsoft.commissionTransport.controller"),
    GET_COACH_MESSAGE("获取教练员信息接口",2,"com.bdsoft.coachMessage.controller"),
    GET_COACH_CAR_MESSAGE("获取教练车信息",2,"com.bdsoft.coachCarMessage.controller"),
    GET_DRIVING_TRAINING_MECHANISM_MESSAGE("获取驾培机构信息",2,"com.bdsoft.drivingorgan.controller"),
    GET_BUS_BASIC_MESSAGE("公交车辆基础信息",2,"com.bdsoft.carBasicsMessage.controller"),
    GET_EMPTY_DRIVE_ORDER_MESSAGE("获取空驶订单信息",1,"com.bdsoft.emptyDriveNumber.controller"),
    GET_EMPTY_DRIVE_ORDER_IMPORT_MESSAGE("获取空驶订单导入信息",1,"com.bdsoft.emptyDriveNumber.controller"),
    GET_CRUISE_CAR_ORDER_MESSAGE("获取巡游车订单信息",2,"com.bdsoft.cruiseCarOrder.controller"),
    GET_CRUISE_CAR_IMPORT_ORDER("获取巡游车导入订单",2,"com.bdsoft.cruiseCarOrder.controller"),
    GET_LONG_DISTANCE_CAR_DATA("获取长途汽车班次线路数据",1,"com.bdsoft.longDistanceCar.controller"),
    GET_IMPORT_LONG_DISTANCE_CAR_DATA("获取长途汽车班次线路导入数据",1,"com.bdsoft.longDistanceCar.controller"),
    GET_LONG_DISTANCE_CAR_FARE("获取长途汽车票务数据",2,"com.bdsoft.longDistanceCarFare.controller"),
    GET_LONG_DISTANCE_BUS("获取长途客运报班数据",2,"com.bdsoft.longdistancebus.controller"),
    GET_LONG_DISTANCE_BUS_FARE("获取长途客运排班数据",2,"com.bdsoft.longdistancebusfare.controller"),
    GET_BUS_LIN_STOP_MESSAGE("公交线路站点信息接口",2,"com.bdsoft.busLineStopMessage.controller.BusLineStopController"),
    IMPORT_BUS_LINE_STOP_MESSAGE("导入公交线路站点信息接口",2,"com.bdsoft.busLineStopMessage.controller.BusLineStopController"),
    SET_TRANSIT_VEHICLE_LINE("获取公交车辆线路关联数据信息",2,"com.bdsoft.busLineStopMessage.controller.TransitVehicleLineController"),
    GET_REGIONAL_PEAK_INDEX("区域高峰指数信息",1,"com.bdsoft.regionalPeakIndex.controller"),
    GET_TRACK_STOP_KELIU("轨道站点客流信息",3,"com.bdsoft.trackStopKeliu.controller"),
    GET_BUS_PASSENGER_FLOW("获取公交客流数据信息",2,"com.bdsoft.passengerFlow.controller.BusPassengerFlowController"),
    GET_TAXI_PASSENGER_FLOW("出租车客流数据信息",2,"com.bdsoft.passengerFlow.controller.TaxiPassengerFlowController"),
    GET_TRACK_PASSENGER_FLOW("获取轨道客流数据信息",2,"com.bdsoft.passengerFlow.controller.TrackPassengerFlowController"),
    GET_ONLINE_CAR_HAILING_ENTERPRISE("获取网约车企业信息",2,"com.bdsoft.onlineCarHailing.controller.OnlineCarHailingEnterpriseController"),
    SET_ONLINE_CAR_HAILING_PEOPLE("获取网约车驾驶人信息1",2,"com.bdsoft.onlineCarHailing.controller.OnlineCarHailingPeopleController"),
    SET_ONLINE_CAR_PEOPLE("获取网约车驾驶人信息2",2,"com.bdsoft.onlineCarHailing.controller.OnlineCarHailingPeopleController"),
    GET_ONLINE_CAR_HAILING_VEHICLE("获取网约车车辆信息",2,"com.bdsoft.onlineCarHailing.controller.OnlineCarHailingVehicleController"),
    GET_NCP_CFXX("网约车驾驶员处罚信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpCfxxController"),
    GET_T_NCP_CKBA("网约车乘客备案信息接收",2,"com.bdsoft.onlineCarHailing.controller.TNcpCkbaController"),
    GET_T_NCP_CKBL("网约车乘客黑名单信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpCkblController"),
    GET_T_NCP_CKPJ("网约车乘客评价信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpCkpjController"),
    GET_T_NCP_CLBX("网约车车辆保险信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpClbxController"),
    GET_T_NCP_JGXX("网约车平台公司服务所在地服务机构信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpJgxxController"),
    GET_T_NCP_SJPX("网约车司机培训信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpSjpxController"),
    GET_T_NCP_SJXY("网约车司机信誉信息",2,"com.bdsoft.onlineCarHailing.controller.TNcpSjxyController"),
    GET_COACH_PREVIOUS_DAY("获取长途大巴前一天到岗客流信息",2,"com.bdsoft.coach.controller"),
    GET_EXPRESSWAY_TRAFFIC_FLOW("获取高速公路车流量客流数据信息",2,"com.bdsoft.expressway.controller"),
    GET_TRAFFIC_MANAGEMENT_BUREAU_PEOPLE("获取交管局人违法信息",2,"com.bdsoft.trafficManagementBureau.controller.TrafficManagementBureauPeopleController"),
    GET_TRAFFIC_MANAGEMENT_BUREAU_VEHICLE("获取交管局车违法信息",2,"com.bdsoft.trafficManagementBureau.controller.TrafficManagementBureauVehicleController"),
    GET_ZFZD_JXW_SCJDGLQYDJZCJBXX("获取市场监管局商户数据信息",2,"com.bdsoft.regulatoryAuthority.controller.ZfzdJxwScjdglqydjzcjbxxController"),
    GET_ZFZD_JXW_SCJDGLGTGSHXX("获取市场监管局人员数据信息",2,"com.bdsoft.regulatoryAuthority.controller.ZfzdJxwScjdglgtgshxxController"),
    GET_XZXKXYGSXX_LZXZXKSJ("获取行政许可信用公示信息、路政行政许可数据信息",2,"com.bdsoft.administrationMessage.controller"),
    GET_KNOWLEDGE_BASE("获取知识库信息",2,"com.bdsoft.knowledgeBaseMessage.controller"),
    GET_ROAD_BLOCK("获取公路阻断信息",2,"com.bdsoft.roadBlockMessage.controller"),
    GET_SITE_MESSAGE("获取站点信息",2,"com.bdsoft.siteMessage.controller"),
    GET_FOREIGN_PORT_PASSENGER_CAR("获取外埠进京客车基础信息",2,"com.bdsoft.foreignPortPassengerCar.controller"),
    GET_BIKE_SHARING_ENTERPRISE("获取共享单车商户数据信息",2,"com.bdsoft.bikeSharing.controller.BikeSharingEnterpriseController"),
    GET_BIKE_SHARING_NO_PARKING_AREA("获取共享单车禁停区信息",2,"com.bdsoft.bikeSharing.controller.BikeSharingNoParkingAreaController"),
    GET_BIKE_SHARING_PARKING_AREA("获取共享自行车停放区信息",2,"com.bdsoft.bikeSharing.controller.BikeSharingParkingAreaController"),
    GET_BIKE_SHARING_VEHICLE("获取共享自行车车辆基本信息",2,"com.bdsoft.bikeSharing.controller.BikeSharingVehicleController"),
    GET_TRAFFIC_CONTROL_BAYONET("交管卡口数据信息",2,"com.bdsoft.trafficControlBayonet.controller"),
    GET_FOREIGN_PORT_CHARTERED_CAR("获取外埠包车备案信息",2,"com.bdsoft.foreignPortCharteredCar.controller"),
    //未配置定时周期
    SET_OVERRUN_TRANSPORT_CASE("获取超限运输数据",2,"com.bdsoft.overrunTransport.controller"),
    DOWN_FILE("超限运输文件下载",2,"com.bdsoft.overrunTransport.controller"),
    SetJgCar_FILE_PATH("导入交管货车基础信息",2,"com.bdsoft.trafficTrucks.controller"),

    //分析主题库数据抽取程序监测内容
    EXTRACT_DP_INIT_ALL("抽取大屏-初始化",1,"com.bdsoft.bigScreenExtract.common.controller"),
    EXTRACT_SKGL_NXSNRZBB("抽取大屏-时空规律-年显示内容指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SKGL_NHFYZZBB("抽取大屏-时空规律-年合法运政指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SKGL_NZDQYXSNRZBB("抽取大屏-时空规律-年重点区域显示内容指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SKGL_RXSNRZBB("抽取大屏-时空规律-日显示内容指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SKGL_RZDQYXSNRZBB("抽取大屏-时空规律-日重点区域显示内容指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SKGL_YZDQYXSNRZBB("抽取大屏-时空规律-月重点区域显示内容指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_ALL("抽取大屏-时空规律-全部指标表",2,"com.bdsoft.bigScreenExtract.skgl.controller"),
    EXTRACT_SJZY_NZBBDATA("数据资源年指标表定时抽取",1,"com.bdsoft.bigScreenExtract.sjzy.controller"),
    EXTRACT_SY_NZBB("抽取大屏-首页-年指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_SY_YZBB("抽取大屏-首页-月指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_SY_YHYZBB("抽取大屏-首页-月行业指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_SY_YZDZBB("抽取大屏-首页-月支队指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_SY_ZDZBB("抽取大屏-首页-支队指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_SY_NYZDZBB("抽取大屏-首页-年或月支队指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    SY_EXTRACT_ALL("抽取大屏-首页-全部指标表",1,"com.bdsoft.bigScreenExtract.sy.controller"),
    EXTRACT_ZFXN_NZBB("抽取大屏-执法效能-年指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_ZFXN_NHYZBB("抽取大屏-执法效能-年行业指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_ZFXN_NZDZBB("抽取大屏-执法效能-年支队指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_ZFXN_RHYZBB("抽取大屏-执法效能-日行业指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_ZFXN_RZDZBB("抽取大屏-执法效能-日支队指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_ZFXN_YZBB("抽取大屏-执法效能-月指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    ZFXN_EXTRACT_ALL("抽取大屏-执法效能-全部指标表",1,"com.bdsoft.bigScreenExtract.zfxn.controller"),
    EXTRACT_AJSL_RZDZBB("抽取大屏-案件审理-日支队指标表",1,"com.bdsoft.bigScreenExtract.ajsl.controller"),
    EXTRACT_AJSL_RZDHYZBB("抽取大屏-案件审理-日支队行业指标表",1,"com.bdsoft.bigScreenExtract.ajsl.controller"),
    AJSL_EXTRACT_ALL("抽取大屏-案件审理-全部指标表",1,"com.bdsoft.bigScreenExtract.ajsl.controller"),
    EXTRACT_ZFJD_NZBB("抽取大屏-法治监督-年指标表",1,"com.bdsoft.bigScreenExtract.fzjd.controller"),
    EXTRACT_ZFJD_NZDZBB("抽取大屏-法治监督-年支队指标表",1,"com.bdsoft.bigScreenExtract.fzjd.controller"),
    EXTRACT_JSJB_RZDZBB("抽取大屏-接诉即办-日支队指标表",1,"com.bdsoft.bigScreenExtract.jsjb.controller"),
    EXTRACT_JSJB_RZDPTZBB("抽取大屏-接诉即办-日支队平台指标表",1,"com.bdsoft.bigScreenExtract.jsjb.controller"),
    EXTRACT_JSJB_RZDHYZBB("抽取大屏-接诉即办-日支队行业指标表",1,"com.bdsoft.bigScreenExtract.jsjb.controller"),
    JSJB_EXTRACT_ALL("抽取大屏-接诉即办-全部指标表",1,"com.bdsoft.bigScreenExtract.jsjb.controller"),

    //数据交换共享程序监测内容
    SGS_CASE_SHARE("执行双公示案件共享-插入新增数据",1,"com.bdsoft.caseShare.controller.CaseSjtwPunishController"),
    SIMPLE_CASE_SHARE_INSERT("执行简易案件共享-插入新增数据",1,"com.bdsoft.caseShare.controller.CaseSimpleController"),
    SIMPLE_CASE_SHARE_UPDATE("执行简易案件共享-更新上传失败的数据",1,"com.bdsoft.caseShare.controller.CaseSimpleController"),
    //未配置定时周期
    COMMON_CASE_SHARE_INSERT("执行一般案件共享-插入新增数据",1,"com.bdsoft.caseShare.controller.CaseCommonController"),
    COMMON_CASE_SHARE_UPDATE("执行一般案件共享-更新上传失败的数据",1,"com.bdsoft.caseShare.controller.CaseCommonController"),

    //服务器实时对接接口
    SET_TLEIS_YWSJ_CFYJXM_DATA("入库执法要素-执法情形数据",1,"com.bdsoft.dataTransformation.codeTable.controller.WfqxController"),
    SET_WFXW_DATA("入库执法要素-违法行为数据",1,"com.bdsoft.dataTransformation.codeTable.controller.WfxwController"),
    SET_WFXW_WFQX_DATA("入库违法行为-违法情形数据",1,"com.bdsoft.dataTransformation.codeTable.controller.WfxwWfqxController"),
    SET_ZFWS_FSSRJKS_C_DATA("入库文书相关-行政处罚缴款书数据",1,"com.bdsoft.dataTransformation.document.controller.ZfwsFssrjksController"),
    SET_ZFWS_JABG_DATA("入库结案报告相关数据",1,"com.bdsoft.dataTransformation.document.controller.ZfwsJabgController"),
    SET_ZFWS_LASP_DATA("处罚文书相关立案审批数据",1,"com.bdsoft.dataTransformation.document.controller.ZfwsLaspController"),
    SET_ZFWS_QLGZS_DATA("入库执法文书权利告知书数据",1,"com.bdsoft.dataTransformation.document.controller.ZfwsQlgzsController"),
    SETZFWS_XWBL_DATA("入库执法文书询问笔录数据",1,"com.bdsoft.dataTransformation.document.controller.ZfwsXwblController"),
    SET_ZFWS_XZCFJDS_DATA("融合老处罚+前置机数据入达梦库(AP_DEV_JTW_DATA_ANALYSIS)",1,"com.bdsoft.dataTransformation.document.controller.ZfwsXzcfjdsController"),
    SET_ZFWS_XZCFSDHZ_DATA("入库执法文书行政处罚送达回证",1,"com.bdsoft.dataTransformation.document.controller.ZfwsXzcfsdhzController"),
    SET_ZFWS_XZCFJDS_ZD_DATA("融合老处罚+前置机数据入达梦库(GXZFZD)",1,"com.bdsoft.dataTransformation.document.controller.ZfwsXzcfjdsController"),
    SET_ZFJC_FYJC_CODE_DATA("入库执法检查-检查防疫检查代码数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcFyjcCodeController"),
    SET_ZFJC_FYJCJG_DATA("入库执法检查-检查防疫结果数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcFyjcjgController"),
    SET_ZFJC_JCDXXX_DATA("入库执法检查-检查对象信息数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcdxxxController"),
    SET_ZFJC_JCGJXX_DATA("入库执法检查-检查轨迹信息数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcgjxxController"),
    SET_ZFJC_JCGKXX_DATA("入库执法检查—检查公开信息数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcgkxxController"),
    SET_ZFJC_JCJBXX_DATA("入库检查基本信息到分析研判模式数据库下",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcjbxxController"),
    SET_ZFJC_JCJBXX_ZD_DATA("入库检查基本信息到共享交通委模式下",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcjbxxController"),
    SET_ZFJC_JCJLXX_DATA("入库执法检查-检查结论数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcjlxxController"),
    SET_ZFJC_JCMBXXX_DATA("入库执法检查-检查模板数据信息",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcmbxxController"),
    SET_ZFJC_JCMK_COD("入库执法检查-检查模块代码数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcmkCodeController"),
    SETZFJC_JCNR_CODE_DATA("入库执法检查-检查内容代码数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcnrCodeController"),
    SET_JCBLRY_DATA("入库执法检查-检查内容",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcnrxxController"),
    SET_ZFJC_JCX_CODE("入库执法检查-检查项代码数据",1,"com.bdsoft.dataTransformation.inspect.controller.ZfjcJcxCodeController"),
    SET_TLEIS_MVIEW_PARK_CAR1_DATA("入库处罚信息暂扣车辆数据",1,"com.bdsoft.dataTransformation.other.controller.TleisMviewParkCar1Controller"),
    SET_YSJ_CZ_YH_DATA("入库出租汽车企业信息",1,"com.bdsoft.dataTransformation.other.controller.YsjCzYhController"),
    SET_TCC_AJB_DA_TA("入库停车场案件表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccAjbController"),
    SETCC_CLCCB_DATA("入库停车场相关-车辆出场表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccClccbController"),
    SET_TCC_CLRCB_DATA("入库停车场相关-车辆入场表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccClrcbController"),
    SET_TCC_FYJSB_DATA("入库停车场相关-费用结算表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccFyjsbController"),
    SET_TCC_JJDB_DATA("入库停车场相关-交接单表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccJjdbController"),
    SET_TCC_NDYSJEBB_DATA("入库停车场-年度预算金额表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccNdysjebController"),
    SET_TCC_TCCB_DATA("入库停车场表信息数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccTccbController"),
    SET_TCC_YYRYSHB_DATA("入库停车场相关-押运人员审核表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccYyryshbController"),
    SET_TCC_ZKCLZDTCCDYB_DATA("入库暂扣车辆支队停车场对应表数据",1,"com.bdsoft.dataTransformation.parkingLot.controller.TccZkclzdtccdybController"),
    SET_PUNISH_CASE_INFO_DATA("导入处罚案件立案信息",1,"com.bdsoft.dataTransformation.punish.controller.PunishCaseInfoController"),
    SET_PUNISH_CASE_INFO_ZD_DATA("导入处罚立案信息(GXZFZD)",1,"com.bdsoft.dataTransformation.punish.controller.PunishCaseInfoController"),
    SET_PUNISH_CASE_PARTY("导入处罚信息-当事人数据",1,"com.bdsoft.dataTransformation.punish.controller.PunishCasePartyController"),
    SET_ZFXW_CFJDXX_DATA("入库立案信息表数据",1,"com.bdsoft.dataTransformation.punish.controller.ZfxwCfjdxxController"),
    SET_ZFWS_JABG_ZD_DATA("入库结案报告相关数据(GXZFZD)",1,"com.bdsoft.dataTransformation.document.controller.ZfwsJabgController"),

    //内部系统
    NETTY_WEBSOCKET("NETTY_WEBSOCKET",1,"com.bdsoft.netty.WebSockerServer"),
    UDP_WEBSOCKET("UDP_WEBSOCKET",1,"com.bdsoft.socket.UDPSocketServer"),
    SET_UP_REDIS("清除Redis缓存,情况Redis存储的所有订单id",1,"com.bdsoft.system.controller"),
    GET_TEAM_DETAILS_DATA("获取取团队详细信息数据",2,"com.bdsoft.TeamMessage.controller"),
    GET_GUIDE_BASIC_INFORMATION_DATA("获取北京市导游基本信息数据",2,"com.bdsoft.tourGuide.controller"),
    GET_TRAVEL_BASIC_INFORMATION_DATA("获取北京市旅行社基本信息数据",2,"com.bdsoft.TravelMass.controller"),
    REDIS_INCR_STAT("入库hbase的计数数据定时入库",2,"com.bdsoft.hbase.controller.RedisDataPersistController"),
    EVALUATION_INDEX_SHARE_ADD("更新10个考核指标数据",1,"com.bdsoft.evaluationIndexShare.controller");
    /**
     * 接口名称(和记录日志表时的接口名称应该保持一致)
     */
    String interfaceName;

    /**
     * 查询日志天数类型：1：查询前一天的 2：查询前三天的,3:查询前七天的
     */
    Integer type;

    /**
     * 定时任务包路径
     * 示例：com.bdsoft.commissionTransport.controller
     */
    String packagePath;

    DataMonitorEnum(String interfaceName, Integer type ,String packagePath){
        this.interfaceName = interfaceName;
        this.type = type;
        this.packagePath = packagePath;
    }

    public Integer getType(){
        return this.type;
    }
    public String getInterfaceName(){
        return this.interfaceName;
    }
    public  String getPackagePath(){
        return this.packagePath;
    }

}
