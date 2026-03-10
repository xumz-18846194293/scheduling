package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcdxxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcgjxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcgjxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcdxxxService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcgjxxService;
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
 * 执法检查_检查轨迹信息 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@Service
@DS("slave_1")
public class ZfjcJcgjxxServiceImpl extends ServiceImpl<ZfjcJcgjxxMapper, ZfjcJcgjxx> implements IZfjcJcgjxxService {
    @Autowired
    private FrontService frontService;
    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private IZfjcJcgjxxService iZfjcJcgjxxService;


    //入库执法检查——检查轨迹信息数据
    @Override
    public void setZfjcJcgjxxData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查轨迹信息数据");
        log.setInterfaceNameUrl("/zfjcJcgjxx/setZfjcJcgjxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcgjxxData = frontService.getZfjcJcgjxxData();
        List<ZfjcJcgjxx> zfjcJcdxxxList=new ArrayList<>();
        List<List<ZfjcJcgjxx>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcgjxxData) {
            count++;
            ZfjcJcgjxx zfjcJcgjxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcgjxx(), false);
            zfjcJcdxxxList.add(zfjcJcgjxx);
            if (zfjcJcdxxxList.size() == 10000) {
                lists.add(zfjcJcdxxxList);
                zfjcJcdxxxList = new ArrayList<ZfjcJcgjxx>();
                Console.log("——导入执法检查_检查轨迹信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcgjxxData.size()) {
                lists.add(zfjcJcdxxxList);
                Console.log("——导入执法检查_检查轨迹信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查轨迹信息——准备入库数据量" + count);

        //保存或更新到数据库
        Boolean result = true;
        for ( List<ZfjcJcgjxx> list : lists) {
            if (result) {
                result = iZfjcJcgjxxService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入执法检查_检查轨迹信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查轨迹信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
