package com.bdsoft.overrunTransport.controller;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.overrunTransport.entity.OverrunTransportFiles;
import com.bdsoft.overrunTransport.service.OverrunTransportCaseService;
import com.bdsoft.overrunTransport.service.OverrunTransportFilesService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;


/**
 * <p>
 * 超限运输数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-12
 */
@RestController
@RequestMapping("/overrunTransportCasee")
public class OverrunTransportCaseController {

    @Autowired //注入service层
    private OverrunTransportCaseService overrunTransportCaseService;

    @Autowired
    private OverrunTransportFilesService overrunTransportFilesService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;


    @Autowired
    private OverrunTransportFilesService overFilesService;

    @RequestMapping("/setOverrunTransportCasee")
    public void setOverrunTransportCase(@RequestBody String json){
//        Console.log("超限运输接口 json="+json);
        SysLog log = new SysLog();
        log.setInterfaceName("获取超限运输数据");
        log.setInterfaceNameUrl("/overrunTransportCasee/setOverrunTransportCasee");
        log.setType("外部接入数据程序监测内容");
        log.setParams(json);
        log.setStartTime(new Date());
        try {
            int dataCount = overrunTransportCaseService.setOverrunTransportCase(json);
            log.setDataCount(dataCount);
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("获取超限运输数据接口调用成功");
        }catch (Exception e){
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            log.setContent("获取超限运输数据接口调用失败："+e.getMessage());
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }

    }

    @RequestMapping("/downfile")
    public void downfile(String id,String type){
        SysLog log = new SysLog();
        log.setInterfaceName("超限运输文件下载");
        log.setInterfaceNameUrl("/overrunTransportCasee/downfile");
        log.setType("外部接入数据程序监测内容");
        log.setParams("id:"+id+",type"+type);
        log.setStartTime(new Date());
        try {
            if("DB".equals(type)){
                QueryWrapper queryWrapper = new QueryWrapper();
                queryWrapper.eq("id",id);
                OverrunTransportFiles overFiles = overrunTransportFilesService.getById(id);
                FileUtil.writeBytes(overFiles.getFileBytes(),FileUtil.newFile("D:\\attach\\download\\"+overFiles.getTId()+".pdf"));
            }else{
                String url = "http://103.83.47.226:8088/serverapp/api/integratedWindow/downloadfile?file_id="+ id;
                String datastr = new SimpleDateFormat("yyMMddHHmmss").format(new Date());
                String fileurl = "D:\\attach\\download\\hutool"+datastr+".pdf";
                long length = HttpUtil.downloadFile(url, FileUtil.file(fileurl));
                Console.log("文件下载成功 大小"+length);
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件下载成功");
                if(length > 0){
                    OverrunTransportFiles files = new OverrunTransportFiles();
                    byte[] bytes = CommonUtils.File2byte(new File(fileurl));
                    files.setId(datastr);
                    files.setType("1");
                    files.setFileBytes(bytes);
                    files.setCreateDate(new Date());
                    boolean res = overFilesService.saveOrUpdate(files);
                    Console.log("文件保存到数据库  状态："+res);
                }
            }
        }catch (Exception e){
            log.setContent("失败");
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        }finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }


}
