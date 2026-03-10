package com.bdsoft.punishCase.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.commissionTransport.entity.HazardousChemicalOrder;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.punishCase.entity.CaseArchiveDirectory;
import com.bdsoft.punishCase.mapper.CaseArchiveDirectoryMapper;
import com.bdsoft.punishCase.service.ICaseArchiveDirectoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.punishCase.service.ICljzSercice;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.PassageOfTimeUtil;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 案件归档目录 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
@Service
@DS("slave_2")
@Slf4j
public class CaseArchiveDirectoryServiceImpl extends ServiceImpl<CaseArchiveDirectoryMapper, CaseArchiveDirectory> implements ICaseArchiveDirectoryService {

    @Autowired
    private ICljzSercice iCljzSercice;

    @Autowired
    public ISysLogService iSysLogService;

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;

    @Autowired
    private FrontService frontService;

    @Autowired
    private CaseArchiveDirectoryMapper caseArchiveDirectoryMapper;

    //时间偏移
    @Value("${passageOfTime}")
    private Integer minute;
    @Autowired
    private ICaseArchiveDirectoryService iCaseArchiveDirectoryService;
    @Override
    public void setCaseArchiveDirectory() {
        TimeInterval timer = DateUtil.timer();
        SysLog orderLog = new SysLog();
        orderLog.setInterfaceName("导入案件归档目录接口");
        orderLog.setInterfaceNameUrl("/caseArchiveDirectory/setCaseArchiveDirectory");
        orderLog.setType("外部接入数据程序监测内容");
        orderLog.setStartTime(new Date());
        // 查询办结案件ID
        List<String> caseIds = frontService.getBjLAXX(passageOfTimeUtil.passageOfTimeHor(-1));
        log.info("待更新案件归档目录条数:{}",caseIds.size());
        if (CollectionUtils.isEmpty(caseIds)) {
            return;
        }

        List<CaseArchiveDirectory> list = iCljzSercice.getCaseArchiveDirectoryByCaseIds(caseIds);

//        List<CaseArchiveDirectory>  list= iCljzSercice.getCaseArchiveDirectory(passageOfTimeUtil.passageOfTimeThree(minute));
//        System.out.println("查询数据："+list);
        try {
            int count = 0;
            List<CaseArchiveDirectory> caseArchiveDirectoryList=new ArrayList<>();
            List<List<CaseArchiveDirectory>> lists=new ArrayList<>();
            for (CaseArchiveDirectory caseArchiveDirectory:list) {
                count++;
    //            CaseArchiveDirectory caseArchiveDirectory = BeanUtil.mapToBean(map, CaseArchiveDirectory.class, false);
                caseArchiveDirectoryList.add(caseArchiveDirectory);
                if (caseArchiveDirectoryList.size()==500){
                    lists.add(caseArchiveDirectoryList);
                    caseArchiveDirectoryList =new ArrayList<>();
                    Console.log("——导入案件归档目录接口——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == list.size()) {
                    lists.add(caseArchiveDirectoryList);
                    Console.log("——导入案件归档目录接口——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }

            if (count > 0) {
                Console.log("——导入案件归档目录接口——准备入库数据量" + count);

                //保存或更新到数据库
                Boolean result = true;
                for (List<CaseArchiveDirectory> data : lists) {
                    // 新增前删除已存在记录
                    caseArchiveDirectoryMapper.removeExists(data);
    //                System.out.println("导入数据："+lists);
                    if (result) {
                        result = iCaseArchiveDirectoryService.saveOrUpdateBatch(data, data.size());
                        Console.log("——导入案件归档目录接口——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }

                if (result) {
                    Console.log("——导入案件归档目录接口——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    orderLog.setContent("导入成功");
                    orderLog.setCode(ResultEnum.SUCCESS.getCode());
                    orderLog.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    orderLog.setContent("导入失败");
                    orderLog.setCode(ResultEnum.FAIL.getCode());
                    orderLog.setDataCount(0);
                }
            } else {
                Console.log("无数据" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                orderLog.setContent("无数据");
                orderLog.setCode(ResultEnum.SUCCESS.getCode());
                orderLog.setDataCount(0);
            }
        } catch (Exception e) {
            orderLog.setCode(500);
            orderLog.setContent(e.getMessage());
            log.error("案卷归档目录同步失败",e);
            throw new RuntimeException(e);
        } finally {
            iSysLogService.saveLog(orderLog);
        }
    }

    @Override
    public void manualAllDataSyc() {
        TimeInterval timer = DateUtil.timer();
        SysLog orderLog = new SysLog();
        orderLog.setInterfaceName("导入案件归档目录接口手动全量更新");
        orderLog.setInterfaceNameUrl("/caseArchiveDirectory/manualAllDataSyc");
        orderLog.setType("外部接入数据程序监测内容");
        orderLog.setStartTime(new Date());
        List<CaseArchiveDirectory> list= iCljzSercice.list();
        List<List<CaseArchiveDirectory>> lists=new ArrayList<>();
        if(!list.isEmpty() && list.size() > 10000) {
            lists = ListUtil.split(list, 10000);
        } else {
            lists.add(list);
        }
        Console.log("——全量同步案件归档目录接口——同步总数：" + list.size() + "____" + timer.intervalMinute());
        int count = 0;
        for(List<CaseArchiveDirectory> data : lists) {
            count++;
            iCaseArchiveDirectoryService.saveOrUpdateBatch(data, data.size());
            Console.log("——全量同步案件归档目录接口——已同步数量：" + count*10000 + "____" + timer.intervalMinute());
        }
        Console.log("——全量同步案件归档目录接口——同步结束：" + list.size() + "____" + timer.intervalMinute());
        orderLog.setContent("全量同步成功");
        orderLog.setCode(ResultEnum.SUCCESS.getCode());
        orderLog.setDataCount(list.size());
        iSysLogService.save(orderLog);
    }
}
