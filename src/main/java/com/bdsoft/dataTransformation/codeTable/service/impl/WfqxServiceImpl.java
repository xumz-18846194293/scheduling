package com.bdsoft.dataTransformation.codeTable.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.bdsoft.dataTransformation.codeTable.mapper.WfqxMapper;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.codeTable.service.IWfqxService;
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
public class WfqxServiceImpl extends ServiceImpl<WfqxMapper, Wfqx> implements IWfqxService {
    @Autowired
    private IWfqxService iWfqxService;
    @Autowired
    private IOldPunishService iOldPunishService;
    @Resource
    private WfqxMapper wfqxMapper;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setTleisYwsjCfyjxmData() {
        try {
            TimeInterval timer = DateUtil.timer();
            SysLog log = new SysLog();
            log.setInterfaceName("入库执法要素-执法情形数据");
            log.setInterfaceNameUrl("/wfqx/setTleisYwsjCfyjxmData");
            log.setType("服务器实时对接");
            log.setStartTime(new Date());
            List<Wfqx> tleisYwsjCfyjxmData = iOldPunishService.getTleisYwsjCfyjxmData();
            System.out.println("执法情形数据量："+tleisYwsjCfyjxmData.size());
            List<Wfqx> wfqxList=new ArrayList<>();
            List<List<Wfqx>> lists=new ArrayList<>();
            int count = 0;
            for (Wfqx wfqx:tleisYwsjCfyjxmData) {
                count++;
//            Wfqx wfqx = BeanUtil.fillBeanWithMap(map, new Wfqx(), false);
                wfqxList.add(wfqx);
                if (wfqxList.size() == 10000) {
                    lists.add(wfqxList);
                    wfqxList = new ArrayList<Wfqx>();
                    Console.log("——导入执法要素_违法情形数据信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == tleisYwsjCfyjxmData.size()) {
                    lists.add(wfqxList);
                    Console.log("——导入执法要素_违法情形数据信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入执法要素_违法情形数据信息——准备入库数据量" + count);
            this.deleteTleisYwsjCfyjxmData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<Wfqx> list : lists) {
                if (result) {
                    result = iWfqxService.saveBatch(list, list.size());
                    Console.log("——导入执法要素_违法情形数据信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入执法要素_违法情形数据信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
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
    public void deleteTleisYwsjCfyjxmData() {
        wfqxMapper.deleteTleisYwsjCfyjxmData();
    }
}
