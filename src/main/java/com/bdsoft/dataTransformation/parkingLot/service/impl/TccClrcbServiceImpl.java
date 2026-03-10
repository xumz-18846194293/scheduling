package com.bdsoft.dataTransformation.parkingLot.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.entity.TccClrcb;
import com.bdsoft.dataTransformation.parkingLot.entity.TccFyjsb;
import com.bdsoft.dataTransformation.parkingLot.mapper.TccClrcbMapper;
import com.bdsoft.dataTransformation.parkingLot.service.ITccClrcbService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.parkingLot.service.ITccFyjsbService;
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
public class TccClrcbServiceImpl extends ServiceImpl<TccClrcbMapper, TccClrcb> implements ITccClrcbService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private ITccClrcbService iTccClrcbService;

    @Autowired
    public ISysLogService iSysLogService;
    @Override
    public void setTccClrcbData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库停车场相关-车辆入场表数据");
        log.setInterfaceNameUrl("/tccClrcb/setTccClrcbData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> tccClrcbData = frontService.getTccClrcbData();
        List<TccClrcb> tccClrcbList=new ArrayList<>();
        List<List<TccClrcb>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:tccClrcbData) {
            count++;
            TccClrcb tccClrcb = BeanUtil.fillBeanWithMap(map, new TccClrcb(), false);
            tccClrcbList.add(tccClrcb);
            if (tccClrcbList.size() == 10000) {
                lists.add(tccClrcbList);
                tccClrcbList = new ArrayList<TccClrcb>();
                Console.log("——导入停车场相关_车辆入场表数据信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == tccClrcbData.size()) {
                lists.add(tccClrcbList);
                Console.log("——导入停车场相关_车辆入场表数据信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入停车场相关_车辆入场表数据信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        for (List<TccClrcb> list : lists) {
            if (result) {
                result = iTccClrcbService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入停车场相关_车辆入场表数据信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入停车场相关_车辆入场表数据信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
