package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcFyjcjg;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcgkxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcgkxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcFyjcjgService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcgkxxService;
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
 * 执法检查_检查公开信息 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@Service
@DS("slave_1")
public class ZfjcJcgkxxServiceImpl extends ServiceImpl<ZfjcJcgkxxMapper, ZfjcJcgkxx> implements IZfjcJcgkxxService {

    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfjcJcgkxxService iZfjcJcgkxxService;

    @Autowired
    public ISysLogService iSysLogService;

    //入库执法检查——检查公开信息数据
    @Override
    public void setZfjcJcgkxxData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查—检查公开信息数据");
        log.setInterfaceNameUrl("/zfjcJcgkxx/setZfjcJcgkxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcgkxxData = frontService.getZfjcJcgkxxData();
        List<ZfjcJcgkxx> zfjcJcgkxxList=new ArrayList<>();
        List<List<ZfjcJcgkxx>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcgkxxData) {
            count++;
            ZfjcJcgkxx zfjcJcgkxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcgkxx(), false);
            zfjcJcgkxxList.add(zfjcJcgkxx);
            if (zfjcJcgkxxList.size() == 10000) {
                lists.add(zfjcJcgkxxList);
                zfjcJcgkxxList = new ArrayList<ZfjcJcgkxx>();
                Console.log("——导入执法检查_检查公开信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcgkxxData.size()) {
                lists.add(zfjcJcgkxxList);
                Console.log("——导入执法检查_检查公开信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查公开信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        for (List<ZfjcJcgkxx> list : lists) {
            if (result) {
                result = iZfjcJcgkxxService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入执法检查_检查公开信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查公开信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
