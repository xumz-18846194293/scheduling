package com.bdsoft.hbase.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.util.TestputData;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.util.CommonUtils;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.filter.*;
import org.apache.hadoop.hbase.util.Bytes;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hbaseTool")
public class ToolHbaseController {

    @Resource
    private HBaseService hbaseService;

    /*
     * 创建HBASE表
     * */
    @RequestMapping("/creatTable")
    public Object creatTable(String tableName){
//        String tableName = "passenger_dangerous_car_gps";
//        String tableName = "online_car_hailing_gps";
        List<String> columnFamily = new ArrayList<>();
        columnFamily.add("data");
        Boolean result = hbaseService.creatTable(tableName,columnFamily);
        System.out.println("建表结果:"+result);
        return "建表结果:"+result;
    }


    /*
     * 遍历查询指定表中的所有数据
     * */
    @RequestMapping("/getResultScanner")
    public Object getResultScanner(String tableName){
        Map<String, Map<String, String>> resultScanner = hbaseService.getResultScanner(tableName);

//        resultScanner.forEach((k, value) -> {
//            System.out.println(k + "--->" + value);
//        });

        return resultScanner;
    }

    /*
     * 添加或更新数据
     * */
    @RequestMapping("/putData")
    public Object putData(String tableName,String numberPlates,int sjcount){
        int count = 0;
        //计时器
        TimeInterval timer = DateUtil.timer();
        try {
            //网约车gps
            if("online_car_hailing_gps".equals(tableName)){
                List<List<OnlineCarHailingGPS>> onlinecarAllList = new ArrayList<>();
                List<OnlineCarHailingGPS> onlinecarList = new ArrayList<>();
                for (int i=0;i<sjcount;i++) {
                    onlinecarList.add(TestputData.getOnlineCarHailingGPS(CommonUtils.getHbaseUuid(numberPlates,null),numberPlates+i,"100","100"));
                    if(onlinecarList.size() == 10){
                        int asjcount =  hbaseService.putListData(tableName,onlinecarList,"data", OnlineCarHailingGPS.class,"uuid");
                        count  = count + asjcount;
                        Console.log( "插入HBASE中 第   "+count + "  条" +"  用时 "+timer.interval()/1000+" 秒");
                        onlinecarList.clear();
//                        Console.log("online_car_hailing_gps数据构建中 ===   "+ i +"  用时 "+timer.interval()/1000+" 秒");
                        Thread.sleep(200);
                    }
                }
                int asjcount =  hbaseService.putListData(tableName,onlinecarList,"data", OnlineCarHailingGPS.class,"uuid");
                count = asjcount + count;
                Console.log("插入HBASE完成："+asjcount+"  用时 "+timer.interval()/1000+" 秒");
            }else if("passenger_dangerous_car_gps".equals(tableName)){//两客一危gps
                String type = "";
                List<PassDangCarGps> passDangCarGpsList = new ArrayList<>();
                for (int i=0;i<sjcount;i++) {
                    if(i<(sjcount / 3)){
                        type="SJ";
                    }else if(i < ((sjcount / 3)+(sjcount / 3))){
                        type="WX";
                    }else{
                        type="LY";
                    }
                    passDangCarGpsList.add(TestputData.getPassDangCarGpsObj(CommonUtils.getHbaseUuid(numberPlates,"2023-03-24 12:00:00"),numberPlates+i,"116.323066","39.989956"));
                    if(passDangCarGpsList.size() == 10000){
                        int asjcount =  hbaseService.putListData(tableName,passDangCarGpsList,"data", PassDangCarGps.class,"uuid");
                        count = asjcount + count;
                        Console.log( "插入HBASE中 第   "+count + "  条" +"  用时 "+timer.interval()/1000+" 秒");
                        passDangCarGpsList.clear();
                        Thread.sleep(200);
                    }
                }
                int asjcount =  hbaseService.putListData(tableName,passDangCarGpsList,"data", PassDangCarGps.class,"uuid");
                count = asjcount + count;
                Console.log("插入HBASE完成："+asjcount+"  用时 "+timer.interval()/1000+" 秒");
            } else if(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION.equals(tableName)){
                List<SingleOperation> singleOperationList = new ArrayList<>();
                for (int i=0;i<sjcount;i++) {
                    singleOperationList.add(TestputData.getSingleOperationObj(CommonUtils.getHbaseUuidSingle()));
                    if(singleOperationList.size() == 10){
                        int asjcount =  hbaseService.putListData(tableName,singleOperationList,"data", SingleOperation.class,"uuid");
                        count  = count + asjcount;
                        Console.log( "插入HBASE中 第   "+count + "  条" +"  用时 "+timer.interval()/1000+" 秒");
                        singleOperationList.clear();
                        Thread.sleep(200);
                    }
                }
                int asjcount =  hbaseService.putListData(tableName,singleOperationList,"data", SingleOperation.class,"uuid");
                count = asjcount + count;
                Console.log("插入HBASE完成："+asjcount+"  用时 "+timer.interval()/1000+" 秒");
            }
            Console.log( "插入成功    "+count + "  条"+"  用时 "+timer.interval()/1000+" 秒");
        }catch (Exception e){
            e.printStackTrace();
            return "插入失败";
        }
        return "插入成功    "+count + "  条";
    }




    /*
     * 遍历查询指定表中的所有数queryDatabygj据
     * */
    @RequestMapping("/queryDataByCount")
    public Object queryDataByCount(String tableName,long count){
        Map<String, Map<String, String>> resultScanner = new HashMap<>();
        try {
            Scan scan = new Scan();
            FilterList list = new FilterList(FilterList.Operator.MUST_PASS_ALL); //数据只要满足一组过滤器中的一个就可以
            PageFilter pageSizefilter = new PageFilter(count);
            list.addFilter(pageSizefilter);
            scan.setFilter(list);
            Console.log("count:"+count);
            resultScanner = hbaseService.queryData(tableName,  scan);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return resultScanner;
    }

    /*
     * 查询GPS轨迹queryDatabygj
     * */
    @RequestMapping("/queryDatabygj")
    public Object queryDatabygj(String tableName,String starTime, String endTIme,String numberPlates){
        Map<String, Map<String, String>> resultScanner = new HashMap<>();
        try {
            Scan scan = new Scan();
            FilterList list = new FilterList(FilterList.Operator.MUST_PASS_ALL); //数据只要满足一组过滤器中的一个就可以
//            SingleColumnValueFilter filter1 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("numberPlates"),
//                    CompareFilter.CompareOp.EQUAL, Bytes.toBytes(numberPlates));
//            list.addFilter(filter1);
//            scan.setFilter(list);
//            long starTimelong =  DateUtil.parse(starTime).getTime();//2017-03-01 22:33:23
//            long endTImelong = DateUtil.parse(endTIme).getTime();
            RowFilter rf1 = new RowFilter(CompareFilter.CompareOp.GREATER_OR_EQUAL,new SubstringComparator(starTime));
            RowFilter rf2 = new RowFilter(CompareFilter.CompareOp.LESS_OR_EQUAL,new SubstringComparator(endTIme));
            Console.log("numberPlates:"+numberPlates+"  starTimelong:"+starTime+" endTImelong:"+endTIme+"");
//            scan.setStartRow(Bytes.toBytes(starTime));
//            scan.setStopRow(Bytes.toBytes(endTIme));
            list.addFilter(rf1);
            list.addFilter(rf2);
            scan.setFilter(list);
            resultScanner = hbaseService.queryData(tableName,  scan);

        }catch (Exception e) {
            e.printStackTrace();
        }
        return resultScanner;
    }

    /*
     * 遍历查询指定表中的所有数据
     * */
    @RequestMapping("/queryDataBydw2")
    public Object queryDataBydw2(String tableName,String starTime, String endTIme,String numberPlates){
        Map<String, Map<String, String>> resultScanner = new HashMap<>();
        try {
            Scan scan = new Scan();
            Console.log("numberPlates:"+numberPlates+"  starTimelong:"+starTime+" endTImelong:"+endTIme+"");
//            scan.setStopRow(Bytes.toBytes(numberPlates));
            //设置取值范围
            scan.setStartRow(starTime.getBytes());//开始的key
            scan.setStopRow(endTIme.getBytes());//结束的key
            resultScanner = hbaseService.queryData(tableName,  scan);

        }catch (Exception e) {
            e.printStackTrace();
        }
        return resultScanner;
    }

    /*
     * 遍历查询指定表中的所有数据
     * */
    @RequestMapping("/queryDataBydw")
    public Object queryDataBydw(String tableName,String endTIme,String numberPlates){
        Map<String, Map<String, String>> resultScanner = new HashMap<>();
        try {
            Scan scan = new Scan();
            Console.log(" endTImelong:"+endTIme+"");
            //设置取值范围
//            scan.setStopRow(endTIme.getBytes());//结束的key
            scan.setFilter(new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("numberPlates"),
                    CompareFilter.CompareOp.EQUAL, Bytes.toBytes(numberPlates)));
            scan.setLimit(1);
            resultScanner = hbaseService.queryData(tableName,  scan);

        }catch (Exception e) {
            e.printStackTrace();
        }
        return resultScanner;
    }
    /*
     * 遍历查询指定表中的所有数据条数
     * */
    @RequestMapping("/rowCountByScanFilter")
    public Object rowCountByScanFilter(String tableName){
        return hbaseService.rowCountByScanFilter(tableName);
    }

    /*
     * 删除数据
     * */
    @RequestMapping("/deletetable")
    public Object deletetable(String tableName){
        String restult;
        try {
            restult =  hbaseService.deletetable(tableName);
        }catch (Exception e){
            restult = e.getMessage();
        }
        return restult;
    }

    /*
     * 遍历查询指定表中的所有数据条数
     * */
    @RequestMapping("/getAllTableNames")
    public Object getAllTableNames(){
        return hbaseService.getAllTableNames();
    }

}
