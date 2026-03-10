package com.bdsoft.punishCase.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.bdsoft.punishCase.entity.CaseExtract;
import com.bdsoft.punishCase.mapper.CaseExtractMapper;
import com.bdsoft.punishCase.service.ICaseExtractService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.punishCase.service.ICljzSercice;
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
 * @since 2023-09-08
 */
@Service
@DS("slave_2")
public class CaseExtractServiceImpl extends ServiceImpl<CaseExtractMapper, CaseExtract> implements ICaseExtractService {

    @Autowired
    private ICljzSercice iCljzSercice;

    @Autowired
    public ISysLogService iSysLogService;


    @Override
    public void setCaseExtract() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入案件扩展信息接口");
        log.setInterfaceNameUrl("/caseExtract/setCaseExtract");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        List<CaseExtract> list = iCljzSercice.getCaseExtract();
//        System.out.println("查询数据："+list);
        List<CaseExtract> caseExtractList=new ArrayList<>();
        List<List<CaseExtract>> lists=new ArrayList<>();
        int count = 0;
        for (CaseExtract caseExtract:list) {
            count++;
//            CaseExtract caseExtract = BeanUtil.mapToBean(map, CaseExtract.class, false);
            caseExtractList.add(caseExtract);
            if (caseExtractList.size()==10000){
                lists.add(caseExtractList);
                caseExtractList =new ArrayList<>();
                Console.log("——导入案件扩展信息接口——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == list.size()) {
                lists.add(caseExtractList);
                Console.log("——导入案件扩展信息接口——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }

        if (count > 0) {
            Console.log("——导入案件扩展信息接口——准备入库数据量" + count);

            //保存或更新到数据库
            Boolean result = true;
            for (List<CaseExtract> data : lists) {
//                System.out.println("导入数据："+lists);
                if (result) {
                    result = this.saveOrUpdateBatch(data, data.size());
                    Console.log("——导入案件扩展信息接口——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }

            if (result) {
                Console.log("——导入案件扩展信息接口——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setDataCount(count);
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setCode(ResultEnum.FAIL.getCode());
                log.setDataCount(0);
            }
        }
        iSysLogService.save(log);
    }
}
