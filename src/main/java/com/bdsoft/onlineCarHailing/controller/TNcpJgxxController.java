package com.bdsoft.onlineCarHailing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.file.FileReader;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.StrBuilder;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ZipUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.onlineCarHailing.entity.TNcpJgxx;
import com.bdsoft.onlineCarHailing.service.ITNcpJgxxService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 网约车平台公司服务所在地服务机构信息 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@RestController
@RequestMapping("/t_ncp_jgxx")
@Log4j
public class TNcpJgxxController {

    @Autowired //注入日志service
    private ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    private ISysConfigService iSysConfigService;

    @Autowired
    private ITNcpJgxxService service;

    //网约车车辆保险信息
    @RequestMapping("/get_t_ncp_jgxx")
    public void get_t_ncp_jgxx(String todate) {
        SysLog sysLog = new SysLog();
        sysLog.setInterfaceName("网约车平台公司服务所在地服务机构信息");
        sysLog.setInterfaceNameUrl("/t_ncp_jgxx/get_t_ncp_jgxx");
        sysLog.setType("外部接入数据程序监测内容");
        sysLog.setStartTime(new Date());
        try {
            String now = DateUtil.now();
            if(StrUtil.isBlank(todate)){
                todate = DateUtil.format(new Date(), "yyyyMMdd");
            }

            //从数据库获取接口地址
            String OnlineCarHailing_JK_URL = iSysConfigService.getValueforName("get_OnlineCarHailing_JK_URL");
            OnlineCarHailing_JK_URL = OnlineCarHailing_JK_URL + "?api=S030009&ask=S3ngvEiZ&date="+todate;
            //从数据库获取文件下载路径
            String fileurl = iSysConfigService.getValueforName("ONLINECAR_T_NCP_JGXX_FILE_PATH");
            //文件路径名称
            String filePath = fileurl+".zip";

            // 删除临时文件
            FileUtil.del(fileurl);
            FileUtil.del(filePath);

            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(OnlineCarHailing_JK_URL, FileUtil.file(filePath));
            log.info("网约车_网约车平台公司服务所在地服务机构信息数据下载大小："+reslutOneSize);
            if(reslutOneSize == 0){
                sysLog.setCode(ResultEnum.FAIL.getCode());
                sysLog.setContent("请求文件下载到临时文件失败");
                sysLog.setDataCount(0);
                return;
            }
            //解压下载文件 返回文件目录
            ZipUtil.unzip(filePath,fileurl);
            //遍历目录下的所有文件
            List<File> fileList = FileUtil.loopFiles(fileurl);
            StrBuilder stringBuffer = StrBuilder.create();

            stringBuffer.append("[");
            for (int i = 0; i <fileList.size() ; i++) {
                if(i!=0){
                    stringBuffer.append(",");
                }
                File file = fileList.get(i);
                FileReader fileReader = new FileReader(file);
                List<String> rows = fileReader.readLines();

                //遍历行
                for (int j = 0; j <rows.size() ; j++) {
                    stringBuffer.append(rows.get(j));
                    //如果不是最后一个则加逗号分割，拼接JSON
                    if(j != rows.size() - 1){
                        stringBuffer.append(",");
                    }
                }

            }
            stringBuffer.append("]");
            Console.log(stringBuffer.toString());
            List<TNcpJgxx> tNcpJgxxList = JSONUtil.toList(stringBuffer.toString(), TNcpJgxx.class);
            log.info("网约车_网约车平台公司服务所在地服务机构信息_JSON转换实体类size："+tNcpJgxxList.size());
            Console.log("网约车_网约车平台公司服务所在地服务机构信息_JSON转换实体类size："+tNcpJgxxList.size());
            for (TNcpJgxx tNcpJgxx : tNcpJgxxList) {
                tNcpJgxx.setUuid(IdUtil.simpleUUID());
                tNcpJgxx.setInDataTime(now);
            }
            boolean result = service.saveOrUpdateBatch(tNcpJgxxList);

            if(result){
                sysLog.setDataCount(tNcpJgxxList.size());
                sysLog.setContent("网约车平台公司服务所在地服务机构信息入库成功");
                sysLog.setCode(ResultEnum.SUCCESS.getCode());
                log.info("网约车_网约车平台公司服务所在地服务机构信息_JSON转换实体类size："+tNcpJgxxList.size());
            }else{
                sysLog.setDataCount(0);
                sysLog.setContent("网约车_网约车平台公司服务所在地服务机构信息_入库失败");
                sysLog.setCode(ResultEnum.FAIL.getCode());
            }
        }catch (Exception e) {
            e.printStackTrace();
            sysLog.setContent("网约车_网约车平台公司服务所在地服务机构信息程序异常:" + e.getMessage());
            sysLog.setDataCount(0);
            sysLog.setCode(ResultEnum.FAIL.getCode());
            log.error("网约车_网约车平台公司服务所在地服务机构信息程序异常：" + e.getMessage());
        }finally {
            sysLog.setCreateTime(new Date());
            sysLog.setEndTime(new Date());
            iSysLogService.save(sysLog);
        }

    }
}
