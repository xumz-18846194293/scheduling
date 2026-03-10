package com.bdsoft.knowledgeBaseMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.knowledgeBaseMessage.entity.KnowledgeBase;
import com.bdsoft.knowledgeBaseMessage.model.KnowledgeBaseModel;
import com.bdsoft.knowledgeBaseMessage.service.IKnowledgeBaseService;
import com.bdsoft.roadBlockMessage.entity.RoadBlock;
import com.bdsoft.roadBlockMessage.model.RoadBlockModel;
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
 * 知识库信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@RestController
@RequestMapping("/knowledgeBase")
public class KnowledgeBaseController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private IKnowledgeBaseService iKnowledgeBaseService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………知识库信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getKnowledgeBase");
        Console.log("知识库信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    @RequestMapping("/setKnowledgeBase")
    public void setKnowledgeBase(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取知识库信息");
        log.setInterfaceNameUrl("/knowledgeBase/setKnowledgeBase");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //知识库信息接口地址
            String GetKnowledgeBase_URL = iSysConfigService.getValueforName("GetKnowledgeBase_URL");
            //知识库信息csv文件本地临时路径
            String GetKnowledgeBase_FILE_PATH = iSysConfigService.getValueforName("GetKnowledgeBase_FILE_PATH");

//            删除临时文件
            FileUtil.del(GetKnowledgeBase_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetKnowledgeBase_URL, FileUtil.file(GetKnowledgeBase_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("知识库信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetKnowledgeBase_FILE_PATH);
            final List<KnowledgeBaseModel> knowledgeBaseResult = reader.read(ResourceUtil.getReader(GetKnowledgeBase_FILE_PATH, CharsetUtil.CHARSET_UTF_8), KnowledgeBaseModel.class);
            Console.log("文件读取数据条数" + knowledgeBaseResult.size());

            //创建实体类list集合，
            List<KnowledgeBase> knowledgeBaseList = new ArrayList<KnowledgeBase>();
            //遍历临时文件
            for (KnowledgeBaseModel model : knowledgeBaseResult) {
                KnowledgeBase knowledgeBase = new KnowledgeBase();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, knowledgeBase);
                //date时间单独处理转换
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())) {
                    knowledgeBase.setUpdateDate( CommonUtils.TimeDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                knowledgeBaseList.add(knowledgeBase);
            }
            boolean result = false;
            Console.log("获取知识库信息数据条数-longdistanceCarList:" + knowledgeBaseList.size());
            if (knowledgeBaseList.size() > 0) {
                //保存或者更新数据
                result = iKnowledgeBaseService.saveOrUpdateBatch(knowledgeBaseList, knowledgeBaseList.size());
                if (result) {
                    Console.log("获取知识库信息请求成功 数据更新" + knowledgeBaseList.size() + " 条");
                    log.setDataCount(knowledgeBaseList.size());
                    log.setContent("知识库信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("知识库信息请求失败");
                    log.setContent("知识库信息保存失败");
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
