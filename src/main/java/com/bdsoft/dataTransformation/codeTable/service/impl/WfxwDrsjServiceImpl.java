package com.bdsoft.dataTransformation.codeTable.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.codeTable.mapper.WfxwDrsjMapper;
import com.bdsoft.dataTransformation.codeTable.service.IWfxwService;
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
 * @since 2022-12-01
 */
@Service
@DS("slave_1")
public class WfxwDrsjServiceImpl extends ServiceImpl<WfxwDrsjMapper, WfXWS> implements IWfxwService {
    @Autowired
    private IWfxwService iWfxwService;
    @Autowired
    private OldPunishService oldPunishService;
    @Resource
    private WfxwDrsjMapper wfxwDrsjMapper;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setWfxwData() {
        try {
            TimeInterval timer = DateUtil.timer();
            SysLog log = new SysLog();
            log.setInterfaceName("入库执法要素-违法行为数据");
            log.setInterfaceNameUrl("/wfxw/setWfxwData");
            log.setType("服务器实时对接");
            log.setStartTime(new Date());
            List<WfXWS> wfxwData = oldPunishService.getWfxwData();
            List<WfXWS> wfxwList=new ArrayList<>();
            List<List<WfXWS>> lists=new ArrayList<>();
            int count = 0;
            for (WfXWS wfxw:wfxwData) {
                count++;
//            Wfxw wfxw = BeanUtil.fillBeanWithMap(map, new Wfxw(), false);
                wfxwList.add(wfxw);
                if (wfxwList.size() == 10000) {
                    lists.add(wfxwList);
                    wfxwList = new ArrayList<WfXWS>();
                    Console.log("——导入执法要素_违法行为数据信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == wfxwData.size()) {
                    lists.add(wfxwList);
                    Console.log("——导入执法要素_违法行为数据信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入执法要素_违法行为数据信息——准备入库数据量" + count);
            this.deleteWfxwData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<WfXWS> list : lists) {
                if (result) {
                    result = iWfxwService.saveBatch(list, list.size());
                    Console.log("——导入执法要素_违法行为数据信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入执法要素_违法行为数据信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setDataCount(count);
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setCode(ResultEnum.FAIL.getCode());
                log.setDataCount(0);
            }
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void deleteWfxwData() {
        wfxwDrsjMapper.deleteWfxwData();
    }


}
