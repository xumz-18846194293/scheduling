package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcblry;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcxCode;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcxCodeMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcxCodeService;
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
 * @since 2022-11-28
 */
@Service
@DS("slave_1")
public class ZfjcJcxCodeServiceImpl extends ServiceImpl<ZfjcJcxCodeMapper, ZfjcJcxCode> implements IZfjcJcxCodeService {

    @Autowired
    private IZfjcJcxCodeService iZfjcJcxCodeService;
    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private FrontService frontService;
    @Resource
    private ZfjcJcxCodeMapper zfjcJcxCodeMapper;

    @Override
    public void setZfjcJcxCode() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查项代码数据");
        log.setInterfaceNameUrl("/zfjcJcxCode/setZfjcJcxCode");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcxCodeData = frontService.getZfjcJcxCode();
        List<ZfjcJcxCode> zfjcJcxCodeList=new ArrayList<>();
        List<List<ZfjcJcxCode>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcxCodeData) {
            count++;
            ZfjcJcxCode zfjcJcxCode = BeanUtil.fillBeanWithMap(map, new ZfjcJcxCode(), false);
            zfjcJcxCodeList.add(zfjcJcxCode);
            if (zfjcJcxCodeList.size() == 10000) {
                lists.add(zfjcJcxCodeList);
                zfjcJcxCodeList = new ArrayList<ZfjcJcxCode>();
                Console.log("——导入执法检查_检查项代码信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcxCodeData.size()) {
                lists.add(zfjcJcxCodeList);
                Console.log("——导入执法检查_检查项代码信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查项代码信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        this.deleteZfjcJcxCodeData();
        for (List<ZfjcJcxCode> list : lists) {
            if (result) {
                result = iZfjcJcxCodeService.saveBatch(list, list.size());
                Console.log("——导入执法检查_检查项代码信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查项代码信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
    public void deleteZfjcJcxCodeData() {
        zfjcJcxCodeMapper.deleteZfjcJcxCodeData();
    }
}
