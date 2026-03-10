package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcblry;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcblryMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcblryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-23
 */
@Service
@DS("slave_1")
public class ZfjcJcblryServiceImpl extends ServiceImpl<ZfjcJcblryMapper, ZfjcJcblry> implements IZfjcJcblryService {

    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfjcJcblryService iZfjcJcblryService;

    @Autowired
    public ISysLogService iSysLogService;
    @Override
    public void SetJcblryData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        List<Map> zfjcFyjcjgData = frontService.getZfjcFyjcjgData();
        List<ZfjcJcblry> zfjcJcblryList=new ArrayList<>();
        List<List<ZfjcJcblry>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcFyjcjgData) {
            count++;
            ZfjcJcblry zfjcJcblry = BeanUtil.fillBeanWithMap(map, new ZfjcJcblry(), false);
            zfjcJcblryList.add(zfjcJcblry);
            if (zfjcJcblryList.size() == 10000) {
                lists.add(zfjcJcblryList);
                zfjcJcblryList = new ArrayList<ZfjcJcblry>();
                Console.log("——导入执法检查_检查办理人员信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcFyjcjgData.size()) {
                lists.add(zfjcJcblryList);
                Console.log("——导入检查_检查办理人员信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入检查_检查办理人员信息——准备入库数据量" + count);

        //保存或更新到数据库
        Boolean result = true;
        for (  List<ZfjcJcblry> list : lists) {
            if (result) {
                result = iZfjcJcblryService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入检查_检查办理人员信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入检查_检查办理人员——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
        } else {
            Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
        }
//            iSysLogService.save(log);
    }
}
