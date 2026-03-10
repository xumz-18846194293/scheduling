package com.bdsoft.administrationMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.administrationMessage.entity.XzxkxygsxxLzxzxksj;
import com.bdsoft.administrationMessage.model.XzxkxygsxxLzxzxksjModel;
import com.bdsoft.administrationMessage.service.IXzxkxygsxxLzxzxksjService;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingVehicle;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingVehicleModel;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 行政许可信用公示信息、路政行政许可数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-07
 */
@RestController
@RequestMapping("/xzxkxygsxxLzxzxksj")
public class XzxkxygsxxLzxzxksjController {
    @Autowired
    private IXzxkxygsxxLzxzxksjService iXzxkxygsxxLzxzxksjService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………行政许可信用公示信息、路政行政许可数据定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getXzxkxygsxxLzxzxksj");
        Console.log("行政许可信用公示信息、路政行政许可数据信息获取接口链接==" + url);
        HttpUtil.get(url);
    }
        @RequestMapping("test")
        public List<Map> test(){
         return    iXzxkxygsxxLzxzxksjService.test();
        }

    @RequestMapping("/setXzxkxygsxxLzxzxksj")
    public void setXzxkxygsxxLzxzxksj() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("获取行政许可信用公示信息、路政行政许可数据信息");
        log.setInterfaceNameUrl("/xzxkxygsxxLzxzxksj/setXzxkxygsxxLzxzxksj");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //行政许可信用公示信息、路政行政许可数据信息接口地址
            String GetXzxkxygsxxLzxzxksj_URL = iSysConfigService.getValueforName("GetXzxkxygsxxLzxzxksj_URL");
            //行政许可信用公示信息、路政行政许可数据信息csv文件本地临时路径
            String GetXzxkxygsxxLzxzxksj_FILE_PATH = iSysConfigService.getValueforName("GetXzxkxygsxxLzxzxksj_FILE_PATH");

//            删除临时文件
            FileUtil.del(GetXzxkxygsxxLzxzxksj_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetXzxkxygsxxLzxzxksj_URL, FileUtil.file(GetXzxkxygsxxLzxzxksj_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("行政许可信用公示信息、路政行政许可数据信息Download size: " + reslutOneSize);


            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetXzxkxygsxxLzxzxksj_FILE_PATH);
            final List<XzxkxygsxxLzxzxksjModel> XzxkxygsxxLzxzxksjresult = reader.read(ResourceUtil.getReader(GetXzxkxygsxxLzxzxksj_FILE_PATH, CharsetUtil.CHARSET_GBK), XzxkxygsxxLzxzxksjModel.class);
            Console.log("文件读取数据条数" + XzxkxygsxxLzxzxksjresult.size());
            //创建实体类list集合，
            List<XzxkxygsxxLzxzxksj> XzxkxygsxxLzxzxksjList = new ArrayList<XzxkxygsxxLzxzxksj>();
            //遍历临时文件
            for (XzxkxygsxxLzxzxksjModel model : XzxkxygsxxLzxzxksjresult) {

                XzxkxygsxxLzxzxksj XzxkxygsxxLzxzxksj = new XzxkxygsxxLzxzxksj();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, XzxkxygsxxLzxzxksj);
                if (!StrUtil.isBlankIfStr(model.getCreateTime())){
                    XzxkxygsxxLzxzxksj.setCreateTime(DateUtil.parse(model.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    XzxkxygsxxLzxzxksj.setUpdateDate(DateUtil.parse(model.getUpdateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getXkJdrq())){
                    XzxkxygsxxLzxzxksj.setXkJdrq(DateUtil.parse(model.getXkJdrq()));
                }
                if (!StrUtil.isBlankIfStr(model.getXkYxqz())){
                    XzxkxygsxxLzxzxksj.setXkYxqz(DateUtil.parse(model.getXkYxqz()));
                }
                if (!StrUtil.isBlankIfStr(model.getXkYxqzi())){
                    XzxkxygsxxLzxzxksj.setXkYxqzi(DateUtil.parse(model.getXkYxqzi()));
                }

                //实体类添加到集合
                XzxkxygsxxLzxzxksjList.add(XzxkxygsxxLzxzxksj);
            }

            boolean result = false;
            Console.log("获取行政许可信用公示信息、路政行政许可数据条数-XzxkxygsxxLzxzxksjList:" + XzxkxygsxxLzxzxksjList.size());
            if (XzxkxygsxxLzxzxksjList.size() > 0) {
                //保存或者更新数据
                result = iXzxkxygsxxLzxzxksjService.saveOrUpdateBatch(XzxkxygsxxLzxzxksjList, XzxkxygsxxLzxzxksjList.size());
                if (result) {
                    Console.log("获取行政许可信用公示信息、路政行政许可数据请求成功 数据更新" + XzxkxygsxxLzxzxksjList.size() + " 条");
                    log.setDataCount(XzxkxygsxxLzxzxksjList.size());
                    log.setContent("行政许可信用公示信息、路政行政许可数据保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("行政许可信用公示信息、路政行政许可数据请求失败");
                    log.setContent("行政许可信用公示信息、路政行政许可数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }

        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }
}
