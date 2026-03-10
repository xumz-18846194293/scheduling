package com.bdsoft.hbase.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;

public class TestputData {

    //网约车GPS测试数据
    public static OnlineCarHailingGPS getOnlineCarHailingGPS(String uuid,String numberPlates,String longitude,String dimension){
        OnlineCarHailingGPS onlineCarHailingGPS = new OnlineCarHailingGPS();
        onlineCarHailingGPS.setUuid(uuid);
        onlineCarHailingGPS.setDriverName("李四");
        onlineCarHailingGPS.setDriverIdCode("223682199607180528");
        onlineCarHailingGPS.setVehicleLicense(numberPlates);
        onlineCarHailingGPS.setGpsTime("2022-03-17 11:46:12");
        onlineCarHailingGPS.setLon(longitude);
        onlineCarHailingGPS.setLat(dimension);
        onlineCarHailingGPS.setSpeed("118.5");
        onlineCarHailingGPS.setOperateType("DISPATCH");
        onlineCarHailingGPS.setOperateTypeName("调度中");
        onlineCarHailingGPS.setPositionType("SJSB");
        onlineCarHailingGPS.setPositionTypeName("司机上班");
        onlineCarHailingGPS.setAzimuth("0.12");
        onlineCarHailingGPS.setWarnStatus("1");
        onlineCarHailingGPS.setAlarmStatus("0");
        onlineCarHailingGPS.setAdminCode("000000");
        onlineCarHailingGPS.setOrderNo("0011211");
        onlineCarHailingGPS.setAltitude("2000");
        onlineCarHailingGPS.setVehStatus("1");
        onlineCarHailingGPS.setEnCode("1");
        onlineCarHailingGPS.setEnCodeName("GCJ-02 测绘局标准");

        return onlineCarHailingGPS;
    }

    //两客一危GPS测试数据
    public static PassDangCarGps getPassDangCarGpsObj(String uuid,String numberPlates,String longitude,String dimension){
        PassDangCarGps passDangCarGps = new PassDangCarGps();
        passDangCarGps.setUuid(uuid);
        passDangCarGps.setDataType("01");
        passDangCarGps.setNumberPlates(numberPlates);
        passDangCarGps.setNumberPlatesColorCode("1");
        passDangCarGps.setNumberPlatesColor("黄色");
        passDangCarGps.setIndustryCategoryCode("SJ");
        passDangCarGps.setIndustryCategory("省际");
        passDangCarGps.setGpsTime("2022-03-13 12:12:12");
        passDangCarGps.setLongitude(longitude);
        passDangCarGps.setLatitude(dimension);
        passDangCarGps.setInstantaneousVelocity("100");
        passDangCarGps.setSpeedometerSpeed("100");
        passDangCarGps.setPositioningStatus("1");
        passDangCarGps.setIgnitionStatus("1");
        passDangCarGps.setSpeedAlarm("0");
        passDangCarGps.setEmergencyAlarm("0");
        passDangCarGps.setFatigueDrivingAlarm("0");
        passDangCarGps.setAzimuth("11221");
        passDangCarGps.setTotalMileage("234010");
        return passDangCarGps;
    }

    //网约车单次运营测试数据
    public static SingleOperation getSingleOperationObj(String uuid) {
        SingleOperation singleOperation = new SingleOperation();
        singleOperation.setUuid(uuid);
        singleOperation.setOrderNo(RandomUtil.randomInt(100000)+"");
        singleOperation.setDriverName(RandomUtil.randomEle(new String[]{"刘天宇","吴泽坤","徐明志","孙应文","石炜"}) + RandomUtil.randomInt(1000));
        singleOperation.setDriverIdCode("23088219960718147X");
        singleOperation.setVehicleLicense("京B2332");
        singleOperation.setRealVehicleLat("2.32323232");
        singleOperation.setRealVehicleLat("4.23232323");
        singleOperation.setDestVehLon("54.323223");
        singleOperation.setDestVehLat("5.232322");
        singleOperation.setOnTime("2022-02-02 12:12:12");
        singleOperation.setOffTime("2022-02-02 15:15:15");
        singleOperation.setRealOnLocation("北京市海淀区中关村国际创新大厦");
        singleOperation.setRealOffLocation("北京市大兴区清源西里");
        singleOperation.setPassengerTel("18846194299");
        singleOperation.setNoneMil("50");
        singleOperation.setWaitMil("14");
        singleOperation.setPassengerTime("50");
        singleOperation.setLowSpeedTime("80");
        singleOperation.setWaitingTime("12");
        singleOperation.setCash("600");
        singleOperation.setElePay("133");
        singleOperation.setPosPay("0");
        singleOperation.setBargain("1");
        singleOperation.setPaid("133");
        singleOperation.setReceivable("133");
        singleOperation.setCallCharge("1");
        singleOperation.setWaitingCharge("4");
        singleOperation.setExtraCharge("1");
        singleOperation.setOtherExtraCharge("");
        singleOperation.setRushAddCharge("1");
        singleOperation.setNightAddCharge("");
        singleOperation.setDynamicsAddCharge("32");
        singleOperation.setSpecialTimes("");
        singleOperation.setSpecialTimesNote("");
        singleOperation.setDriverIncome("122");
        singleOperation.setDriverReceivable("122");
        singleOperation.setTransPriceType("");
        singleOperation.setPosAgency("");
        singleOperation.setEPay("");
        singleOperation.setCalStatus("1");
        singleOperation.setCalTime("");
        singleOperation.setBillStatus("0");
        singleOperation.setOrderTime("2022-02-02");
        singleOperation.setOperateFlag("1");
        singleOperation.setDataSource("");
        singleOperation.setReceiveTime(DateUtil.now());

        return singleOperation;
    }
}
