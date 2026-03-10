package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcdxxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmbxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcmbxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcmbxxService;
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
 * @since 2022-11-24
 */
@Service
@DS("slave_1")
public class ZfjcJcmbxxServiceImpl extends ServiceImpl<ZfjcJcmbxxMapper, ZfjcJcmbxx> implements IZfjcJcmbxxService {

    @Autowired
    private FrontService frontService;
    @Autowired
    private IZfjcJcmbxxService iZfjcJcmbxxService;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setZfjcJcmbxxxData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查模板数据信息");
        log.setInterfaceNameUrl("/zfjcJcmbxxx/setZfjcJcmbxxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcmbxxxData = frontService.getZfjcJcmbxxxData();
        List<ZfjcJcmbxx> zfjcJcdxxxList=new ArrayList<>();
        List<List<ZfjcJcmbxx>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcmbxxxData) {
            count++;
            ZfjcJcmbxx zfjcJcmbxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcmbxx(), false);
            zfjcJcdxxxList.add(zfjcJcmbxx);
            if (zfjcJcdxxxList.size() == 10000) {
                lists.add(zfjcJcdxxxList);
                zfjcJcdxxxList = new ArrayList<ZfjcJcmbxx>();
                Console.log("——导入执法检查_检查模板信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcmbxxxData.size()) {
                lists.add(zfjcJcdxxxList);
                Console.log("——导入执法检查_检查模板信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查模板信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        for (List<ZfjcJcmbxx> list : lists) {
            if (result) {
                result = iZfjcJcmbxxService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入执法检查_检查模板信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查模板信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
