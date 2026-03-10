package com.bdsoft.hbase.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.enums.ReturnDataError;
import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.util.mapUtil;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.service.IForeignCarGpsService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.*;
import org.apache.hadoop.hbase.CompareOperator;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.filter.*;
import org.apache.hadoop.hbase.util.Bytes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

import static com.bdsoft.hbase.constant.DataTypeConstant.ONLINE_CAR_HAILING_GPS;
import static com.bdsoft.hbase.constant.DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS;

/**
 * 查询轨迹与定位方法
 */
@RestController
@RequestMapping("/queryFineGps")
public class QueryFineGPSController {

    @Resource
    private HBaseService hbaseService;

    /**
     *  停运车辆在两客一危GPS中命中方法
     * @return
     */
    @RequestMapping("/fineBus")
    public ResultData fineBus(){
        ResultData resultData = new ResultData();
        //创建HBASE查询器
        Scan scan = new Scan();
        try {

            String cph = FilterStrUtil.filterChinese("");

            //循环开始时间
            String dateStr = "2022-09-30 00:00:00";
            Date dataStart = DateUtil.parse(dateStr);
            Date dataEnd = null;

            //计算第二天的时间
            int datacount = 1;


            List<PassDangCarGps> datas = new ArrayList<>();

            //如果第二天时间等于循环结束时间推出循环
            do{
                dataEnd = DateUtil.offset(dataStart, DateField.DAY_OF_MONTH, datacount);

                long starTimelong =  dataStart.getTime();//开始时间戳
                StringBuffer strTime = new StringBuffer();
                strTime.append(cph+"_");
                strTime.append(starTimelong);

                long endTImelong = dataEnd.getTime();//结束时间戳
                StringBuffer finishTime = new StringBuffer();
                finishTime.append(cph+"_");
                finishTime.append(endTImelong);

                System.out.println("开始RowKey："+strTime.toString());
                System.out.println("结束RowKey："+finishTime.toString());

                scan.setStartRow(strTime.toString().getBytes());
                scan.setStopRow(finishTime.toString().getBytes());

                FilterList filterList = new FilterList();
                PageFilter pageFilter = new PageFilter(1);
                filterList.addFilter(pageFilter);
                System.out.println(DateUtil.date().toString());

                //查询HBASE
                Map<String, Map<String, String>> resultScanner = hbaseService.queryData(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,  scan);
                System.out.println(DateUtil.date().toString());
                Console.log("=======查询网约车订单信息结果: "+resultScanner.size());
                for(String key:resultScanner.keySet()){
                    PassDangCarGps passDangCarGps =  BeanUtil.fillBeanWithMap(resultScanner.get(key), new PassDangCarGps(), false);
                    datas.add(passDangCarGps);
                }
                //把结束时间赋值给开始时间
                dataStart = dataEnd;
            }while ( DateUtil.format(dataStart, "yyyy-MM-dd HH:mm:ss").equals(DateUtil.parse("2022-10-13 00:00:00")));


            resultData.setCode(datas.size());
            resultData.setData(datas);
        }catch (Exception e){
            e.printStackTrace();
        }

        return resultData;
    }

}
