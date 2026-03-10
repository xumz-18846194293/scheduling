package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcblry;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcnrxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcnrxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcnrxxService;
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
 * @since 2022-11-23
 */
@Service
@DS("slave_1")
public class ZfjcJcnrxxServiceImpl extends ServiceImpl<ZfjcJcnrxxMapper, ZfjcJcnrxx> implements IZfjcJcnrxxService {

    @Autowired
    private FrontService frontService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IZfjcJcnrxxService iZfjcJcnrxxService;
    @Override
    public void SetJcblryData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查内容");
        log.setInterfaceNameUrl("/zfjcJcnrxx/SetZfjcJcnrxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map>  getzfjcJcnrxxData= frontService.getzfjcJcnrxxData();
        List<ZfjcJcnrxx> zfjcJcnrxxList=new ArrayList<>();
        List<List<ZfjcJcnrxx>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:getzfjcJcnrxxData) {
            count++;
            ZfjcJcnrxx zfjcJcnrxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcnrxx(), false);
            zfjcJcnrxxList.add(zfjcJcnrxx);
            if (zfjcJcnrxxList.size() == 10000) {
                lists.add(zfjcJcnrxxList);
                zfjcJcnrxxList = new ArrayList<ZfjcJcnrxx>();
                Console.log("——导入执法检查_检查内容信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == getzfjcJcnrxxData.size()) {
                lists.add(zfjcJcnrxxList);
                Console.log("——导入执法检查_检查内容信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查内容信息——准备入库数据量" + count);

        //保存或更新到数据库
        Boolean result = true;
        for ( List<ZfjcJcnrxx> list : lists) {
            if (result) {
                result = iZfjcJcnrxxService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入执法检查_检查内容信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查内容信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
