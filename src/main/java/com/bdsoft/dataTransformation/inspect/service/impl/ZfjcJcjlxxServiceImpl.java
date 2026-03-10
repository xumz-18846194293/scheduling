package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcblry;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjlxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcjlxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjlxxService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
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
 * 执法检查_检查结论信息 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-23
 */
@Service
@DS("slave_1")
public class ZfjcJcjlxxServiceImpl extends ServiceImpl<ZfjcJcjlxxMapper, ZfjcJcjlxx> implements IZfjcJcjlxxService {
    @Autowired
    private FrontService frontService;
    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private IZfjcJcjlxxService iZfjcJcjlxxService;
    @Resource
    private ZfjcJcjlxxMapper zfjcJcjlxxMapper;

    @Override
    public void SetZfjcJcjlxxData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查结论数据");
        log.setInterfaceNameUrl("/zfjcJcjlxx/SetZfjcJcjlxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> jcblryData = frontService.getZfjcJcjlxxData();
        List<ZfjcJcjlxx> zfjcJcjlxxList=new ArrayList<>();
        List<List<ZfjcJcjlxx>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:jcblryData) {
            count++;
            ZfjcJcjlxx zfjcJcjlxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcjlxx(), false);
            zfjcJcjlxxList.add(zfjcJcjlxx);
            if (zfjcJcjlxxList.size() == 10000) {
                lists.add(zfjcJcjlxxList);
                zfjcJcjlxxList = new ArrayList<ZfjcJcjlxx>();
                Console.log("——导入执法检查_检查结论信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == jcblryData.size()) {
                lists.add(zfjcJcjlxxList);
                Console.log("——导入执法检查_检查结论信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查结论信息——准备入库数据量" + count);

        //保存或更新到数据库
        Boolean result = true;
        for (List<ZfjcJcjlxx> list : lists) {
            if (result) {
                result = iZfjcJcjlxxService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入执法检查_检查结论信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查结论信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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

    @Override
    public String getLastUpdateTime() {
        return zfjcJcjlxxMapper.getLastUpdateTime();
    }


}
