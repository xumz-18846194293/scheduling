package com.bdsoft.dataMonitorLog.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataMonitorLog.entity.SysSyncDelLog;
import com.bdsoft.dataMonitorLog.service.ISysSyncDelLogService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 各包推送数据到前置机需删除记录日志表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-27
 */
@RestController
@RequestMapping("/sysSyncDelLog")
public class SysSyncDelLogController {
    /*
     * 定时任务
     * */
    public void timedTask() {
        Console.log("……各包推送数据到前置机需删除记录日志表定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getSysSyncDelLog");
        Console.log("各包推送数据到前置机需删除记录日志表定时任务调用接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @Autowired
    private ISysSyncDelLogService iSysSyncDelLogService;

    @Autowired
    private ISysLogService iSysLogService;

    /*
     * @description: 查询删除各包推送数据到前置机需删除记录数据
     * @author: lyc
     * @date: 2022/12/27 17:14
     * @param:
     * @return:
     **/
    @RequestMapping("delSysSyncDelLogData")
    public ResultData  delSysSyncDelLogData(){
        ResultData resultData=new ResultData();
        SysLog log = new SysLog();
        log.setInterfaceName("删除各包推送数据到前置机需删除记录数据");
        log.setInterfaceNameUrl("/sysSyncDelLog/delSysSyncDelLogData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            List<SysSyncDelLog> sysSyncDelLogs = iSysSyncDelLogService.delSysSyncDelLogData();
            if (sysSyncDelLogs.size()==0){
                resultData.setMessage("暂无数据要删除");
            }else {
                resultData.setMessage("数据删除成功");
            }
            resultData.setCode(200);
            log.setCode(200);
            log.setDataCount(sysSyncDelLogs.size());
            log.setContent("删除成功");
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
            resultData.setCode(500);
            resultData.setMessage("数据删除失败");
            log.setCode(500);
            log.setContent("数据删除失败");
            iSysLogService.save(log);
        }
        return resultData;
    }

}
