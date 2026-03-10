package com.bdsoft.trafficTrucks.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.trafficTrucks.entity.JgProCars;
import com.bdsoft.trafficTrucks.model.JgProCarsModel;
import com.bdsoft.trafficTrucks.service.IJgProCarsService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  交管货车基础信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@RestController
@RequestMapping("/jgProCars")
public class JgProCarsController {

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    @Autowired //注入交管货物service层
    private IJgProCarsService iJgProCarsService;
    /**
     * 导入交管货车基础信息接口
     */
    @RequestMapping("/setHazardousChemicalOrder")
    @Transactional
    public void setHazardousChemicalOrder() {
        TimeInterval timer = DateUtil.timer();
        Console.log("——导入交管货车基础信息开始——");
        SysLog carLog = new SysLog();
        carLog.setInterfaceName("导入交管货车基础信息");
        carLog.setInterfaceNameUrl("/jgProCars/setHazardousChemicalOrder");
        carLog.setType("外部接入数据程序监测内容");
        carLog.setStartTime(new Date());

        try {
            String SetJgProCarFILE_PATH = iSysConfigService.getValueforName("SetJgCar_FILE_PATH");
            //创建订单实体类list集合，
            List<List<JgProCars>> lists = new ArrayList<List<JgProCars>>();
            List<JgProCars> jgProCarsList = new ArrayList<JgProCars>();
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取导入文件
            final List<JgProCarsModel> oderOneresult = reader.read(ResourceUtil.getReader(SetJgProCarFILE_PATH, CharsetUtil.CHARSET_UTF_8), JgProCarsModel.class);
            Console.log("——导入交管货车基础信息——读取CSV完成——" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
            //遍历导入文件
            int count = 0;
            for (JgProCarsModel carsOne : oderOneresult) {
                count++;
                JgProCars jgProCars = new JgProCars();
                //copy导入文件值到 实体类
                BeanUtils.copyProperties(carsOne, jgProCars);

                jgProCarsList.add(jgProCars);
                if (jgProCarsList.size() == 10000) {
                    lists.add(jgProCarsList);
                    jgProCarsList.clear();
                    Console.log("——导入交管货车基础信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == oderOneresult.size()) {
                    lists.add(jgProCarsList);
                    Console.log("——导入交管货车基础信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }

            if (count > 0) {
                Console.log("——导入交管货车基础信息——准备入库数据量" + count);

                //保存或更新到数据库
                Boolean result = true;
                for (List<JgProCars> list : lists) {
                    if (result) {
                        result = iJgProCarsService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入交管货车基础信息——已导入数据" + list.size() + "   耗时" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }
                if (result) {
                    Console.log("——导入交管货车基础信息——导入成功" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    carLog.setContent("导入成功");
                    carLog.setCode(ResultEnum.SUCCESS.getCode());
                    carLog.setDataCount(count);
                } else {
                    Console.log("交管货车基础信息导入失败" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    carLog.setContent("交管货车基础信息导入失败");
                    carLog.setCode(ResultEnum.FAIL.getCode());
                    carLog.setDataCount(0);
                }
            } else {
                Console.log("交管货车基础信息无数据" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                carLog.setContent("交管货车基础信息无数据");
                carLog.setDataCount(0);
                carLog.setCode(ResultEnum.SUCCESS.getCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            Console.log("交管货车基础信息导入失败" + timer.intervalMinute());//花费分钟数
            carLog.setContent("交管货车基础信息程序异常:" + e.getMessage());
            carLog.setDataCount(0);
            carLog.setCode(ResultEnum.FAIL.getCode());
        }finally {
            carLog.setCreateTime(new Date());
            carLog.setEndTime(new Date());
            //保存日志
            iSysLogService.save(carLog);
        }

    }


}
