package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjlxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmkCode;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcmkCodeMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcmkCodeService;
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
public class ZfjcJcmkCodeServiceImpl extends ServiceImpl<ZfjcJcmkCodeMapper, ZfjcJcmkCode> implements IZfjcJcmkCodeService {
    @Autowired
    private FrontService frontService;
    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private IZfjcJcmkCodeService iZfjcJcmkCodeService;
    @Resource
    private ZfjcJcmkCodeMapper zfjcJcmkCodeMapper;
    //入库获取执法检查_检查模块代码数据
    @Override
    public void setZfjcJcmkCod() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查模块代码数据");
        log.setInterfaceNameUrl("/zfjcJcmkCode/setZfjcJcmkCod");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcmkCodeData = frontService.getZfjcJcmkCode();
        List<ZfjcJcmkCode> zfjcJcmkCodeList=new ArrayList<>();
        List<List<ZfjcJcmkCode>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcmkCodeData) {
            count++;
            ZfjcJcmkCode zfjcJcmkCode = BeanUtil.fillBeanWithMap(map, new ZfjcJcmkCode(), false);
            zfjcJcmkCodeList.add(zfjcJcmkCode);
            if (zfjcJcmkCodeList.size() == 10000) {
                lists.add(zfjcJcmkCodeList);
                zfjcJcmkCodeList = new ArrayList<ZfjcJcmkCode>();
                Console.log("——导入执法检查_检查模块代码信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcmkCodeData.size()) {
                lists.add(zfjcJcmkCodeList);
                Console.log("——导入执法检查_检查模块代码信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查模块代码信息——准备入库数据量" + count);
        this.deleteZfjcJcmkCodeData();
        //保存或更新到数据库
        Boolean result = true;
        for (List<ZfjcJcmkCode> list : lists) {
            if (result) {
                result = iZfjcJcmkCodeService.saveBatch(list, list.size());
                Console.log("——导入执法检查_检查模块代码信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查模块代码信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
    public void deleteZfjcJcmkCodeData() {
        zfjcJcmkCodeMapper.deleteZfjcJcmkCodeData();
    }
}
