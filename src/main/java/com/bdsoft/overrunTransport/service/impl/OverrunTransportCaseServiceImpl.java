package com.bdsoft.overrunTransport.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.overrunTransport.entity.OverrunTransportCase;
import com.bdsoft.overrunTransport.entity.OverrunTransportFiles;
import com.bdsoft.overrunTransport.mapper.OverrunTransportCaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.overrunTransport.model.OverrunTransportModel;
import com.bdsoft.overrunTransport.service.OverrunTransportCaseService;
import com.bdsoft.overrunTransport.service.OverrunTransportFilesService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 超限运输数据 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-12
 */
@Service
public class OverrunTransportCaseServiceImpl extends ServiceImpl<OverrunTransportCaseMapper, OverrunTransportCase> implements OverrunTransportCaseService {

    @Autowired //注入系统配置service
    private ISysConfigService iSysConfigService;

    @Autowired
    private OverrunTransportFilesService overFilesService;


    /**
     * 超限运输实现类
     * @param json
     * @return
     */
    @Override
    public int setOverrunTransportCase(String json) throws Exception{
        //json转成实体类model
        OverrunTransportModel overrunTransportModel = JSONUtil.toBean(json, OverrunTransportModel.class);
//        Console.log("超限运输接口 overrunTransportModel="+overrunTransportModel.toString());
        //超限运输数据
        OverrunTransportCase over = new OverrunTransportCase();
        //单独处理时间
        if (!StrUtil.isBlankIfStr(overrunTransportModel.getTxfinishtime())){
            overrunTransportModel.setTxfinishtime(DateUtil.date(overrunTransportModel.getTxfinishtime()));
        }
        if (!StrUtil.isBlankIfStr(overrunTransportModel.getTxstarttime())){
            overrunTransportModel.setTxstarttime(DateUtil.date(overrunTransportModel.getTxstarttime()));
        }
        if (!StrUtil.isBlankIfStr(overrunTransportModel.getEnd_time())){
            overrunTransportModel.setEnd_time(DateUtil.date(overrunTransportModel.getEnd_time()));
        }
        BeanUtil.copyProperties(overrunTransportModel, over);

        //超限运输获取文件流URL
        String getPasscheck_Url = iSysConfigService.getValueforName("getPasscheck_Url");

        //超限运输数据信息通行证文件路径
        String GetPasscheck_PATH = iSysConfigService.getValueforName("GetPasscheck_PATH");

        //超限运输数据信息护送方案文件路径
        String GetEscortSchemoe_PATH = iSysConfigService.getValueforName("GetEscortSchemoe_PATH");

        //存储文件集合
        List<OverrunTransportFiles> overrunTransportFilesList = new ArrayList<>();

        //判断是否有通行证下载
        if(StrUtil.isNotEmpty(overrunTransportModel.getPasscheck())){
            OverrunTransportFiles overrunFiles =  downfile(overrunTransportModel,null,getPasscheck_Url,GetPasscheck_PATH);
            if(overrunFiles!=null){
                overrunTransportFilesList.add(overrunFiles);
            }
        }
        //判断是否有护送方案下载
        if(overrunTransportModel.getEscort_schemoe()!=null && overrunTransportModel.getEscort_schemoe().size()>0){
            List<OverrunTransportModel.escort_schemoe> escortSchemoeList = overrunTransportModel.getEscort_schemoe();
            for (OverrunTransportModel.escort_schemoe escortSchemoe:escortSchemoeList) {
                OverrunTransportFiles overrunFiles =  downfile(overrunTransportModel,escortSchemoe,getPasscheck_Url,GetEscortSchemoe_PATH);
                if(overrunFiles!=null){
                    overrunTransportFilesList.add(overrunFiles);
                }
            }
        }

        //保存超限运输数据
        boolean result = this.saveOrUpdate(over);
//        Console.log("超限运输接口 数据库保存---实体类result="+result);
        if(result && overrunTransportFilesList.size()>0){
            boolean fileresult = overFilesService.saveOrUpdateBatch(overrunTransportFilesList, overrunTransportFilesList.size());
            Console.log("超限运输接口 数据库保存--文件result="+fileresult);
        }
        return 1;
    }

    /**
     * 下载护送方案或通行证
     * @param overModel
     * @param schemoe
     * @param getPasscheck_Url
     * @param filepath
     * @return
     */
    public OverrunTransportFiles downfile(OverrunTransportModel overModel, OverrunTransportModel.escort_schemoe schemoe,
                                          String getPasscheck_Url,String filepath){
        //删除临时文件
        FileUtil.del(filepath);
        OverrunTransportFiles files = new OverrunTransportFiles();
        if(schemoe == null){
            String url = getPasscheck_Url + overModel.getPasscheck();
            //通过http下载文件
            long length = HttpUtil.downloadFile(url, FileUtil.file(filepath));
//            Console.log("超限__通行证文件length：" + length);
            //判断下载文件是否为空
            if(length==0){
                return null;
            }
            byte[] bytes = CommonUtils.File2byte(new File(filepath));
            files.setId(overModel.getPasscheck());
            files.setTId(overModel.getTxzh());
            files.setFileType("pdf");
            files.setFileName("通行证");
            files.setType("0");
            files.setFileBytes(bytes);
            files.setCreateDate(new Date());
        }else{
            String url = getPasscheck_Url + schemoe.getFile_id();
//            Console.log("获取超限护送方案文件接口路径：" + url);
            //通过http下载文件
            long length = HttpUtil.downloadFile(url, FileUtil.file(filepath));
//            Console.log("超限__护送方案文件下载length：" + length);
            //判断下载文件是否为空
            if(length==0){
                return null;
            }
            byte[] bytes = CommonUtils.File2byte(new File(filepath));
            files.setId(schemoe.getFile_id());
            files.setTId(overModel.getTxzh());
            files.setFileType(schemoe.getFile_type());
            files.setFileName(schemoe.getFile_name());
            files.setType("1");
            files.setFileBytes(bytes);
            files.setCreateDate(new Date());
        }
        return files;
    }




}
