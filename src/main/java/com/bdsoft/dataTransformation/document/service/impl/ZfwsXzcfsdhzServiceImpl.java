package com.bdsoft.dataTransformation.document.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.bdsoft.dataTransformation.document.mapper.ZfwsXzcfsdhzMapper;
import com.bdsoft.dataTransformation.document.service.IZfwsLaspService;
import com.bdsoft.dataTransformation.document.service.IZfwsXzcfsdhzService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
@Service
@DS("slave_1")
public class ZfwsXzcfsdhzServiceImpl extends ServiceImpl<ZfwsXzcfsdhzMapper, ZfwsXzcfsdhz> implements IZfwsXzcfsdhzService {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsXzcfsdhzService iZfwsXzcfsdhzService;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setZfwsXzcfsdhzData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法文书行政处罚送达回证");
        log.setInterfaceNameUrl("/zfwsXzcfsdhz/setZfwsXzcfsdhzData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            TimeInterval timer = DateUtil.timer();

            List<ZfwsXzcfsdhz> qzjZfwsXzcfsdhzDate = frontService.getQzjZfwsXzcfsdhzDate();
            List<ZfwsXzcfsdhz> lcfZfwsXzcfsdhzDate = oldPunishService.getLcfZfwsXzcfsdhzDate();
            qzjZfwsXzcfsdhzDate.addAll(lcfZfwsXzcfsdhzDate);
            List<ZfwsXzcfsdhz> fuseList = qzjZfwsXzcfsdhzDate.stream().distinct().collect(Collectors.toList());
            List<ZfwsXzcfsdhz> zfwsXzcfsdhzList = new ArrayList<>();
            List<List<ZfwsXzcfsdhz>> lists = new ArrayList<>();
            int count = 0;
            Map<String,ZfwsXzcfsdhz> map=new HashMap();
            for (ZfwsXzcfsdhz zfwsLasp : fuseList) {
                map.put(zfwsLasp.getId(),zfwsLasp);
            }
            for (String key : map.keySet()) {
                count++;
                zfwsXzcfsdhzList.add(map.get(key));
                if (zfwsXzcfsdhzList.size() == 10000) {
                    lists.add(zfwsXzcfsdhzList);
                    zfwsXzcfsdhzList = new ArrayList<ZfwsXzcfsdhz>();
                    Console.log("——导入执法文书_行政处罚送达回证——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfwsXzcfsdhzList);
                    Console.log("——导入执法文书_行政处罚送达回证—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Boolean result = true;
            for ( List<ZfwsXzcfsdhz> list : lists) {
                if (result) {
                    result = iZfwsXzcfsdhzService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入执法文书_行政处罚送达回证——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入执法文书_行政处罚送达回证——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }

        }catch (Exception e){
            log.setContent("导入失败"+e.getMessage()+e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        }finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }
}
