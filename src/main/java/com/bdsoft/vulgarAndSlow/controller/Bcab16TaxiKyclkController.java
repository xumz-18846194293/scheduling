package com.bdsoft.vulgarAndSlow.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingEnterprise;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingEnterpriseModel;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import com.bdsoft.vulgarAndSlow.entity.Bcab16TaxiKyclk;
import com.bdsoft.vulgarAndSlow.mode.Bcab16TaxiKyclkModel;
import com.bdsoft.vulgarAndSlow.service.IBcab16TaxiKyclkService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-02-21
 */
@RestController
@RequestMapping("/bcab16TaxiKyclk")
public class Bcab16TaxiKyclkController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private IBcab16TaxiKyclkService iBcab16TaxiKyclkService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………教练车信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getBcab16TaxiKyclk");
        Console.log("教练车信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("/setBcab16TaxiKyclk")
    public void setBcab16TaxiKyclk(){
        SysLog log = new SysLog();

        try {
            log.setInterfaceName("获取低速慢行手动导入信息");
            log.setInterfaceNameUrl("/bcab16TaxiKyclk/setBcab16TaxiKyclk");
            log.setType("外部接入数据程序监测内容");
            log.setStartTime(new Date());
            String GetBcab16TaxiKyclk_FILE_PATH = iSysConfigService.getValueforName("GetBcab16TaxiKyclk_FILE_PATH");
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetBcab16TaxiKyclk_FILE_PATH);
            final List<Bcab16TaxiKyclkModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetBcab16TaxiKyclk_FILE_PATH, CharsetUtil.CHARSET_GBK), Bcab16TaxiKyclkModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());
            //创建实体类list集合，

            List<Bcab16TaxiKyclk> bcab16TaxiKyclkList = new ArrayList<Bcab16TaxiKyclk>();
            for (Bcab16TaxiKyclkModel model : TrainnYehcresult) {
                Bcab16TaxiKyclk bcab16TaxiKyclk = new Bcab16TaxiKyclk();
                BeanUtils.copyProperties(model, bcab16TaxiKyclk);
                bcab16TaxiKyclk.setId(IdUtil.simpleUUID());
                bcab16TaxiKyclkList.add(bcab16TaxiKyclk);
            }

            boolean result = false;
            Console.log("获取低速慢行数据条数-longdistanceCarList:" + bcab16TaxiKyclkList.size());
            if (bcab16TaxiKyclkList.size() > 0) {
                //保存或者更新数据
                result = iBcab16TaxiKyclkService.saveOrUpdateBatch(bcab16TaxiKyclkList, bcab16TaxiKyclkList.size());
                if (result) {
                    Console.log("获取低速慢行信息请求成功 数据更新" + bcab16TaxiKyclkList.size() + " 条");
                    log.setDataCount(bcab16TaxiKyclkList.size());
                    log.setContent("低速慢行数据保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("低速慢行数据请求失败");
                    log.setContent("低速慢行数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
