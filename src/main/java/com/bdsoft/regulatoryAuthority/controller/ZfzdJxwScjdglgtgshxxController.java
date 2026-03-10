package com.bdsoft.regulatoryAuthority.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.regulatoryAuthority.entity.ZfzdJxwScjdglgtgshxx;
import com.bdsoft.regulatoryAuthority.entity.ZfzdJxwScjdglqydjzcjbxx;
import com.bdsoft.regulatoryAuthority.model.ZfzdJxwScjdglgtgshxxModel;
import com.bdsoft.regulatoryAuthority.model.ZfzdJxwScjdglqydjzcjbxxModel;
import com.bdsoft.regulatoryAuthority.service.IZfzdJxwScjdglgtgshxxService;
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

/**
 * <p>
 * 市场监管局人员 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@RestController
@RequestMapping("zfzdJxwScjdglgtgshxx")
public class ZfzdJxwScjdglgtgshxxController {
    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IZfzdJxwScjdglgtgshxxService iZfzdJxwScjdglgtgshxxService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………市场监管局人员数据信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfzdJxwScjdglgtgshxx");
        Console.log("市场监管局人员数据信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入市场监管局人员数据信息
     */
    @RequestMapping("/SetZfzdJxwScjdglgtgshxx")
    public void SetZfzdJxwScjdglgtgshxx(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取市场监管局人员数据信息");
        log.setInterfaceNameUrl("/zfzdJxwScjdglgtgshxx/SetZfzdJxwScjdglgtgshxx");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //市场监管局人员数据接口地址
            String GetZfzdJxwScjdglgtgshxx_URL = iSysConfigService.getValueforName("GetZfzdJxwScjdglgtgshxx_URL");
            //市场监管局人员数据信息csv文件本地临时路径
            String GetZfzdJxwScjdglgtgshxx_FILE_PATH = iSysConfigService.getValueforName("GetZfzdJxwScjdglgtgshxx_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetZfzdJxwScjdglgtgshxx_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetZfzdJxwScjdglgtgshxx_URL, FileUtil.file(GetZfzdJxwScjdglgtgshxx_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("市场监管局人员数据信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetZfzdJxwScjdglgtgshxx_FILE_PATH);
            final List<ZfzdJxwScjdglgtgshxxModel> zfzdJxwScjdglgtgshxxResult = reader.read(ResourceUtil.getReader(GetZfzdJxwScjdglgtgshxx_FILE_PATH, CharsetUtil.CHARSET_UTF_8), ZfzdJxwScjdglgtgshxxModel.class);
            Console.log("文件读取数据条数" + zfzdJxwScjdglgtgshxxResult.size());

            //创建实体类list集合，
            List<ZfzdJxwScjdglgtgshxx> zfzdJxwScjdglgtgshxxList = new ArrayList<ZfzdJxwScjdglgtgshxx>();
            //遍历临时文件
            for (ZfzdJxwScjdglgtgshxxModel model : zfzdJxwScjdglgtgshxxResult) {
                ZfzdJxwScjdglgtgshxx zfzdJxwScjdglqydjzcjbxx = new ZfzdJxwScjdglgtgshxx();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, zfzdJxwScjdglqydjzcjbxx);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getEstDate())){
                    zfzdJxwScjdglqydjzcjbxx.setEstDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getEstDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getApproveDate())){
                    zfzdJxwScjdglqydjzcjbxx.setApproveDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getApproveDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getCancelDate())){
                    zfzdJxwScjdglqydjzcjbxx.setCancelDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getCancelDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getRevokeDate())){
                    zfzdJxwScjdglqydjzcjbxx.setRevokeDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getRevokeDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getOperationDate())){
                    zfzdJxwScjdglqydjzcjbxx.setOperationDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getOperationDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getExchangetime())){
                    zfzdJxwScjdglqydjzcjbxx.setExchangetime(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getRegIndivBaseId()),"yyyy-MM-dd HH:mm:ss"));
                }
                zfzdJxwScjdglgtgshxxList.add(zfzdJxwScjdglqydjzcjbxx);
            }
            boolean result = false;
            Console.log("获取市场监管局人员数据信息条数-longdistanceCarList:" + zfzdJxwScjdglgtgshxxList.size());
            if (zfzdJxwScjdglgtgshxxList.size() > 0) {
                //保存或者更新数据
                result = iZfzdJxwScjdglgtgshxxService.saveOrUpdateBatch(zfzdJxwScjdglgtgshxxList, zfzdJxwScjdglgtgshxxList.size());
                if (result) {
                    Console.log("获取市场监管局人员数据请求成功 数据更新" + zfzdJxwScjdglgtgshxxList.size() + " 条");
                    log.setDataCount(zfzdJxwScjdglgtgshxxList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("市场监管局人员数据信息保存成功");
                } else {
                    Console.log("市场监管局人员数据信息请求失败");
                    log.setContent("市场监管局人员数据信息保存失败");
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
            //保存日志
            iSysLogService.save(log);
        }

    }
}
