package com.bdsoft.dataTransformation.other.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.entity.WfxwWfqx;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.codeTable.service.IWfqxService;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.mapper.TleisMviewParkCar1Mapper;
import com.bdsoft.dataTransformation.other.service.ITleisMviewParkCar1Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@Service
@DS("slave_1")
public class TleisMviewParkCar1ServiceImpl extends ServiceImpl<TleisMviewParkCar1Mapper, TleisMviewParkCar1> implements ITleisMviewParkCar1Service {
    @Autowired
    private ITleisMviewParkCar1Service iTleisMviewParkCar1Service;
    @Autowired
    private IOldPunishService iOldPunishService;
    @Resource
    private TleisMviewParkCar1Mapper tleisMviewParkCar1Mapper;
    @Autowired
    private ISysLogService iSysLogService;
    //入库处罚信息暂扣车辆数据
    @Override
    public void setTleisMviewParkCar1Data() {
        try {
            TimeInterval timer = DateUtil.timer();
            SysLog log = new SysLog();
            log.setInterfaceName("入库处罚信息暂扣车辆数据");
            log.setInterfaceNameUrl("/tleisMviewParkCar1/setTleisMviewParkCar1Data");
            log.setType("服务器实时对接");
            log.setStartTime(new Date());
            List<TleisMviewParkCar1> tleisMviewParkCar1Data = iOldPunishService.getTleisMviewParkCar1Data();
            List<TleisMviewParkCar1> tleisMviewParkCar1List=new ArrayList<>();
            List<List<TleisMviewParkCar1>> lists=new ArrayList<>();
            int count = 0;
            for (TleisMviewParkCar1 tleisMviewParkCar1:tleisMviewParkCar1Data) {
                count++;
//            TleisMviewParkCar1 tleisMviewParkCar1 = BeanUtil.fillBeanWithMap(map, new TleisMviewParkCar1(), false);
                tleisMviewParkCar1List.add(tleisMviewParkCar1);
                if (tleisMviewParkCar1List.size() == 10000) {
                    lists.add(tleisMviewParkCar1List);
                    tleisMviewParkCar1List = new ArrayList<TleisMviewParkCar1>();
                    Console.log("——导入处罚信息暂扣车辆数据信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == tleisMviewParkCar1Data.size()) {
                    lists.add(tleisMviewParkCar1List);
                    Console.log("——导入处罚信息暂扣车辆数据信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入处罚信息暂扣车辆数据信息——准备入库数据量" + count);
//        this.deleteTleisMviewParkCar1Data();
            //保存或更新到数据库
            Boolean result = true;
            for (List<TleisMviewParkCar1> list : lists) {
                if (result) {
                    result = iTleisMviewParkCar1Service.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入处罚信息暂扣车辆数据信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入处罚信息暂扣车辆数据信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void deleteTleisMviewParkCar1Data() {
        tleisMviewParkCar1Mapper.deleteTleisMviewParkCar1Data();
    }
}
