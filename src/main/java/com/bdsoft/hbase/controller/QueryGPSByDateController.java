package com.bdsoft.hbase.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.TourGuideInfo;
import com.bdsoft.hbase.model.GPSTempExcel;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.service.ITourGuideInfoService;
import com.bdsoft.hbase.vo.GpsDataByDateVo;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingVehicle;
import com.bdsoft.onlineCarHailing.service.IOnlineCarHailingVehicleService;
import com.bdsoft.util.ResultData;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.filter.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 通过日期查询GPS数据
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName QueryGPSByDateController.java
 * @createTime 2023年06月08日 11:31:00
 */
@RestController
@RequestMapping("/queryGpsByDate")
public class QueryGPSByDateController {

    @Resource
    private HBaseService hbaseService;

    @Autowired
    private IOnlineCarHailingVehicleService vehicleService;

    @Autowired
    private ITourGuideInfoService tourGuideInfoService;

    //作废
    @RequestMapping("/getGPSData")
    public ResultData getGPSData(String param){
        String[] params = param.split("_");
        String start = params[0];
        String end = params[1];
        String fileName = params[2];
        String pathPreffix = "/home/QueryFineGPS3/";
        //返回实体类
        ResultData resultData = new ResultData();
        //创建条件查询
        FilterList filterList = new FilterList(FilterList.Operator.MUST_PASS_ALL);
        Scan scan = new Scan();
//        System.out.println("------查询开始时间"+ start +"-----");
//        京Q71V09_1671770604000_2734486e
        RowFilter rowFilter = new RowFilter(CompareFilter.CompareOp.GREATER_OR_EQUAL, new RegexStringComparator(".*_"+ start +".*_.*"));
        filterList.addFilter(rowFilter);
//        System.out.println("------查询结束时间"+ end +"-----");
        RowFilter rowFilterl = new RowFilter(CompareFilter.CompareOp.LESS, new RegexStringComparator(".*_"+ end +".*_.*"));
        filterList.addFilter(rowFilterl);
//        PageFilter pageFilter = new PageFilter(1);
//        filterList.addFilter(pageFilter);
        scan.setFilter(filterList);
//        hbaseService.queryDataByDate2(DataTypeConstant.ONLINE_CAR_HAILING_GPS, scan, pathPreffix + fileName + ".csv");
        return resultData;
    }

    //按日期查询网约车GPS
    @RequestMapping("/getGPSData2")
    public ResultData getGPSData2(){
        List<String> times = getDate();
        //返回实体类
        ResultData resultData = new ResultData();
        String pathPreffix = "/home/QueryFineGPS3/";
        List<OnlineCarHailingVehicle> vehicleList = vehicleService.list();
        for(String time : times) {
            for(OnlineCarHailingVehicle vehicle : vehicleList) {
                StringBuffer start = new StringBuffer(),end = new StringBuffer();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(DateUtil.parse(time));
                //创建条件查询
                Scan scan = new Scan();
                start.append("京");
                end.append("京");
                start.append(vehicle.getPlateNo());
                end.append(vehicle.getPlateNo());
                start.append("_");
                end.append("_");
                start.append(calendar.getTime().getTime());
                System.out.println("------查询开始"+ start.toString() +"-----");
                scan.setStartRow(start.toString().getBytes());
                calendar.add(Calendar.DATE, 1);
                end.append(calendar.getTime().getTime());
                System.out.println("------查询截至"+ end.toString() +"-----");
                scan.setStopRow(end.toString().getBytes());
//                hbaseService.queryDataByDate2(DataTypeConstant.ONLINE_CAR_HAILING_GPS, scan, pathPreffix + time.replaceAll("-","") + "_wyc.csv");
            }
        }
        return resultData;
    }

    //按日期查询旅游车GPS
    @RequestMapping("/getGPSData3")
    public ResultData getGPSData3(){
//        List<String> times = getDate(mounth);
        String[] times = new String[]{"2023-01-05","2023-01-06","2023-01-18","2023-01-19","2023-01-29","2023-02-02","2023-02-08","2023-02-11","2023-02-16","2023-02-25","2023-02-28"
                ,"2023-03-02","2023-03-03","2023-03-10","2023-03-15","2023-03-24","2023-03-25","2023-03-28","2023-03-31","2023-04-02","2023-04-04","2023-04-06","2023-04-12"
                ,"2023-04-14","2023-04-17","2023-04-23","2023-05-05","2023-05-09","2023-05-11","2023-05-12","2023-05-16","2023-05-18","2023-05-20","2023-05-27","2023-05-30"
                ,"2023-01-21","2023-01-22","2023-01-23","2023-01-24","2023-01-25","2023-01-26","2023-01-27","2023-04-05","2023-04-29","2023-04-30","2023-05-01","2023-05-02"
                ,"2023-05-03"};
        //返回实体类
        ResultData resultData = new ResultData();
        String pathPreffix = "/home/QueryFineGPS3/";
        List<TourGuideInfo> tourGuideInfoList = tourGuideInfoService.list();
        for(String time : times) {
            for(TourGuideInfo tourGuideInfo : tourGuideInfoList) {
                StringBuffer start = new StringBuffer(),end = new StringBuffer();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(DateUtil.parse(time));
                //创建条件查询
                Scan scan = new Scan();
                start.append(tourGuideInfo.getClhm());
                end.append(tourGuideInfo.getClhm());
                start.append("_");
                end.append("_");
                start.append(calendar.getTime().getTime());
//                System.out.println("------查询开始"+ start.toString() +"-----");
                scan.setStartRow(start.toString().getBytes());
                calendar.add(Calendar.DATE, 1);
                end.append(calendar.getTime().getTime());
//                System.out.println("------查询截至"+ end.toString() +"-----");
                scan.setStopRow(end.toString().getBytes());
//                hbaseService.queryDataByDate3(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS, scan, pathPreffix + time.replaceAll("-","") + "_lyc.csv");
            }
        }
        return resultData;
    }

    //查询excel中的车辆指定时间的gps数据
    @RequestMapping("/getGPSByCphAndTime")
    public ResultData getGPSByCphAndTime(){
        //返回实体类
        ResultData resultData = new ResultData();
        String fileName = "C:\\wzk\\项目\\交通委\\GPS临时统计\\机场高速收费信息（有效数据）.xls";
        ExcelReader reader = ExcelUtil.getReader(fileName);
        reader.addHeaderAlias("收费广场", "payAddress");
        reader.addHeaderAlias("车牌号", "plateNum");
        reader.addHeaderAlias("定位时间", "gpsTime");
        List<GPSTempExcel> excelDataList = reader.readAll(GPSTempExcel.class);
        resultData.setData(excelDataList);
        return resultData;
    }

    public static void main(String[] args) {
        //返回实体类
        ResultData resultData = new ResultData();
        String fileName = "C:\\wzk\\项目\\交通委\\GPS临时统计\\机场高速收费信息（有效数据）.xls";
        ExcelReader reader = ExcelUtil.getReader(fileName);
        reader.addHeaderAlias("收费广场", "payAddress");
        reader.addHeaderAlias("车牌号", "plateNum");
        reader.addHeaderAlias("定位时间", "gpsTime");
        List<GPSTempExcel> excelDataList = reader.readAll(GPSTempExcel.class);
        resultData.setData(excelDataList);
        System.out.println(JSONUtil.parse(excelDataList).toJSONString(1));
    }

    private static List<String> getDate() {
        List<String> mounthList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MONTH, 0);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.add(Calendar.MONTH, 0);
        int max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < max; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i + 1);
            String day = sdf.format(calendar.getTime());
            System.out.println(day);
            mounthList.add(day);
        }
        calendar.add(Calendar.MONTH, 1);
        max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < max; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i + 1);
            String day = sdf.format(calendar.getTime());
            System.out.println(day);
            mounthList.add(day);
        }
        calendar.add(Calendar.MONTH, 1);
        max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < max; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i + 1);
            String day = sdf.format(calendar.getTime());
            System.out.println(day);
            mounthList.add(day);
        }
        calendar.add(Calendar.MONTH, 1);
        max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < max; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i + 1);
            String day = sdf.format(calendar.getTime());
            System.out.println(day);
            mounthList.add(day);
        }
        calendar.add(Calendar.MONTH, 1);
        max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int i = 0; i < max; i++) {
            calendar.set(Calendar.DAY_OF_MONTH, i + 1);
            String day = sdf.format(calendar.getTime());
            System.out.println(day);
            mounthList.add(day);
        }
        return mounthList;
    }
}
