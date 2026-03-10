package com.bdsoft.LawEnforcementInspection.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.LawEnforcementInspection.entity.Zfcl;
import com.bdsoft.LawEnforcementInspection.entity.Zfry;
import com.bdsoft.LawEnforcementInspection.service.IZfclService;
import com.bdsoft.LawEnforcementInspection.service.IZfryService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.apache.zookeeper.data.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.LawEnforcementInspection.controller
 * @Author: lyc
 * @CreateTime: 2023-03-03  14:12
 * @Description: TODO
 * @Version: 1.0
 */
@RestController
@RequestMapping("/enforceTheLaw")
public class EnforceTheLawController {

    @Autowired
    private ISysConfigService iSysConfigService;
    //注入执法车辆Service
    @Autowired
    private IZfclService iZfclService;
    //注入执法人员Service
    @Autowired
    private IZfryService iZfryService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………执法人员、车辆点位信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getEnforceTheLaw");
        Console.log("执法人员、车辆点位信息获取接口链接=="+url);
        HttpUtil.get(url);
    }



    /*
     * @description:获取执法人员，车辆点位信息并入库
     * @author: lyc
     * @date: 2023/3/3 14:15
     * @param:
     * @return:
     **/
    @RequestMapping("/setEnforceTheLaw")
    private void setEnforceTheLaw(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取执法人员、车辆点位信息");
        log.setInterfaceNameUrl("/enforceTheLaw/setEnforceTheLaw");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        TimeInterval timer = DateUtil.timer();

        try {
            //网约车驾驶人信息接口地址
            String GetEnforceTheLaw_URL = iSysConfigService.getValueforName("GetEnforceTheLaw_URL");
            String result = HttpUtil.get(GetEnforceTheLaw_URL);
//                          //返回的数据转为JSONObject
//            JSONObject jsonObject = JSONObject.parseObject(result);
            cn.hutool.json.JSONObject jsonObject = JSONUtil.parseObj(result);
            //date数据格式：{person:[{},{}],vehicle:[{},{}]}
            String date = jsonObject.getStr("data");
            JSONObject jsonData = JSONObject.parseObject(date);
            //车辆数据json数组
            JSONArray vehicles = jsonData.getJSONArray("vehicle");
            //人员数据json数组
            JSONArray persons = jsonData.getJSONArray("person");
//            //存放执法车辆数据结果集
            List<Zfcl> zfclList=new ArrayList<>();
            //存放执法人员数据结果集
            List<Zfry> zfryList=new ArrayList<>();
            SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//yyyy-MM-dd HH:mm:ss
//            String timestamp="1677729494";
//            long date_temp = Long.valueOf(timestamp);
//            String date_string = sdf.format(new Date(date_temp * 1000L));
//            System.out.println(date_string);
            for (int i = 0; i <vehicles.size() ; i++) {
                //转为实体类
                Zfcl zfcl = JSONUtil.toBean(vehicles.get(i).toString(), Zfcl.class);
                zfcl.setUuid(IdUtil.simpleUUID());
                if(StrUtil.isNotEmpty(zfcl.getLastutc())){
                    zfcl.setLastutc(sdf.format(new Date( Long.valueOf(zfcl.getLastutc())* 1000L)));
                }
                zfclList.add(zfcl);
            }
            for (int i = 0; i <persons.size() ; i++) {
                Zfry zfry = JSONUtil.toBean(persons.get(i).toString(), Zfry.class);
                zfry.setUuid(IdUtil.simpleUUID());
                if(StrUtil.isNotEmpty(zfry.getLastutc())){
                    zfry.setLastutc(sdf.format(new Date( Long.valueOf(zfry.getLastutc())* 1000L)));
                }
                zfryList.add(zfry);
            }
            boolean clStatus = iZfclService.saveBatch(zfclList, zfclList.size());
            boolean ryStatus = iZfryService.saveBatch(zfryList, zfryList.size());
            if (clStatus) {
                Console.log("——导入执法车辆点位信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入执法车辆点位信息成功");
                log.setDataCount(zfclList.size());
            } else {
                Console.log("导入执法车辆点位信息失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入执法车辆点位信息失败");
                log.setDataCount(0);
            }

            if (ryStatus) {
                Console.log("——导入执法人员点位信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入执法人员点位信息成功");
                log.setDataCount(zfclList.size());
            } else {
                Console.log("导入执法人员点位信息失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入执法车人员位信息失败");
                log.setDataCount(zfryList.size());
            }
        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
    }

}