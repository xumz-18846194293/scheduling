package com.bdsoft.dataTransformation.parkingLot.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.entity.TccClrcb;
import com.bdsoft.dataTransformation.parkingLot.entity.TccYyryshb;
import com.bdsoft.dataTransformation.parkingLot.mapper.TccYyryshbMapper;
import com.bdsoft.dataTransformation.parkingLot.service.ITccClrcbService;
import com.bdsoft.dataTransformation.parkingLot.service.ITccYyryshbService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
 * @since 2022-11-30
 */
@Service
@DS("slave_1")
public class TccYyryshbServiceImpl extends ServiceImpl<TccYyryshbMapper, TccYyryshb> implements ITccYyryshbService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private ITccYyryshbService iTccYyryshbService;

    @Autowired
    public ISysLogService iSysLogService;
    @Override
    public void setTccYyryshbData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库停车场相关-押运人员审核表数据");
        log.setInterfaceNameUrl("/tccYyryshb/setTccYyryshbData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> tccYyryshbData = frontService.getTccYyryshbData();
        List<TccYyryshb> tccYyryshbList=new ArrayList<>();
        List<List<TccYyryshb>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:tccYyryshbData) {
            count++;
            TccYyryshb tccYyryshb = BeanUtil.fillBeanWithMap(map, new TccYyryshb(), false);
            tccYyryshbList.add(tccYyryshb);
            if (tccYyryshbList.size() == 10000) {
                lists.add(tccYyryshbList);
                tccYyryshbList = new ArrayList<TccYyryshb>();
                Console.log("——导入停车场相关_押运人员审核表数据信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == tccYyryshbData.size()) {
                lists.add(tccYyryshbList);
                Console.log("——导入停车场相关_押运人员审核表数据信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入停车场相关_押运人员审核表数据信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        for (List<TccYyryshb> list : lists) {
            if (result) {
                result = iTccYyryshbService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入停车场相关_押运人员审核表数据信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入停车场相关_押运人员审核表数据信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
    }
}
