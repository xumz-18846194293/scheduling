package com.bdsoft.evaluationIndexShare.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService2;
import com.bdsoft.evaluationIndexShare.entity.TblGxKxzb;
import com.bdsoft.evaluationIndexShare.service.TblGxKxzbQueryService;
import com.bdsoft.evaluationIndexShare.service.TblGxKxzbService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * @ClassName: TblGxKxzbController
 * @Author
 * @Date 2022/11/28
 * @Version 1.0
 */
@RestController
@RequestMapping("/evaluationIndexShare")
@Slf4j
public class TblGxKxzbController {
    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    public TblGxKxzbService tblGxKxzbService;

    @Autowired
    public TblGxKxzbQueryService tblGxKxzbQueryService;

    @Autowired
    private DpCommonService dpCommonService;

    @Autowired
    private DpCommonService2 dpCommonService2;

    @GetMapping("/toAdd")
    public ResultData toAdd() {
        SysLog log = new SysLog();
        log.setInterfaceName("更新10个考核指标数据");
        log.setInterfaceNameUrl("/evaluationIndexShare/toAdd");
        log.setType("内部系统");
        log.setStartTime(new Date());
        try {
            log.setContent("更新10个考核指标数据");
//            dpCommonService.doBeforeInsert();
//            dpCommonService2.doBeforeInsert();
            // 需要重新计算的年份、月份数据
            Integer startYear = 2022;
            Integer startMonth = 1;
            String startNY = String.valueOf(startYear) + (startMonth > 9 ? String.valueOf(startMonth) : "0" + String.valueOf(startMonth));
            Calendar cal = Calendar.getInstance();
            int endYear = cal.get(Calendar.YEAR);
            int endMonth = cal.get(Calendar.MONTH) + 1;
            String endNY = String.valueOf(cal.get(Calendar.YEAR)) + ((endMonth > 9 ? endMonth : "0" + endMonth));
            // 查询需要更新的月度数据
            List<TblGxKxzb> monthList = tblGxKxzbQueryService.getMonthListForInsert(startNY, endNY);
            // 查询需要更新的年度数据
            List<TblGxKxzb> yearList = tblGxKxzbQueryService.getYearListForInsert(String.valueOf(startYear), String.valueOf(endYear));
            // 批量删除需更新的记录
            tblGxKxzbService.batchDeleteByNf(startYear);
            tblGxKxzbService.batchDeleteByYf(startYear, startMonth);
            // 批量保存需更新的记录
            monthList.addAll(yearList);
            if (monthList != null && monthList.size() > 0) {
                Iterator<TblGxKxzb> it = monthList.iterator();
                Date currDate = new Date();
                while (it.hasNext()) {
                    TblGxKxzb one = it.next();
                    one.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                    one.setCjsj(currDate);
                    one.setGxsj(currDate);
                }
                tblGxKxzbService.batchInsert(monthList);
            }
            log.setDataCount(monthList == null ? 0 : monthList.size());
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("更新10个考核指标数据成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("更新10个考核指标数据成功");
        } catch (Exception e) {
            log.setContent("更新10个考核指标数据失败：" + e.getMessage() + e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("更新10个考核指标数据失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAddKhzb");
            log.info("…………开始执行-更新10个考核指标数据………" + url);
            Console.log("…………开始执行-更新10个考核指标数据………" + url);
            HttpUtil.get(url);
        });
    }
}
