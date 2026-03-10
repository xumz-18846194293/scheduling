package com.bdsoft.administrativeLicense.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.bdsoft.administrativeLicense.controller.AdministrativeLicenseApplicationController;
import com.bdsoft.administrativeLicense.entity.AdministrativeLicenseApplication;
import com.bdsoft.administrativeLicense.entity.AdministrativeLicenseFiles;
import com.bdsoft.administrativeLicense.mapper.AdministrativeLicenseApplicationMapper;
import com.bdsoft.administrativeLicense.model.AdministrativeLicenseApplicationModel;
import com.bdsoft.administrativeLicense.model.FileModel;
import com.bdsoft.administrativeLicense.model.JsonModel;
import com.bdsoft.administrativeLicense.service.IAdministrativeLicenseApplicationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.administrativeLicense.service.IAdministrativeLicenseFilesService;
import com.bdsoft.overrunTransport.entity.OverrunTransportFiles;
import com.bdsoft.overrunTransport.model.OverrunTransportModel;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 路政行政许可申请书 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
@Service
public class AdministrativeLicenseApplicationServiceImpl extends ServiceImpl<AdministrativeLicenseApplicationMapper, AdministrativeLicenseApplication> implements IAdministrativeLicenseApplicationService {

    @Autowired //注入系统配置service
    private ISysConfigService iSysConfigService;

    @Autowired
    private AdministrativeLicenseApplicationController administrativeLicenseApplicationController;

    @Autowired
    private IAdministrativeLicenseFilesService administrativeLicenseFilesService;

    @Resource
    private AdministrativeLicenseApplicationMapper administrativeLicenseApplicationMapper;

    @Override
    public void setAdministrativeLicenseApplication(String json) {
        //路政审批许可数据获取文件流URL
        String getAdministrativeLicenseFileUrl = iSysConfigService.getValueforName("getAdministrativeLicenseFileUrl");

        //路政审批许可数据信息文件路径
        String getAdministrativeLicenseFilePath = iSysConfigService.getValueforName("getAdministrativeLicenseFilePath");
        AdministrativeLicenseApplicationModel administrativeLicenseApplicationModel = JSONUtil.toBean(json, AdministrativeLicenseApplicationModel.class);
        AdministrativeLicenseApplication administrativeLicenseApplication=new AdministrativeLicenseApplication();
        BeanUtil.copyProperties(administrativeLicenseApplicationModel, administrativeLicenseApplication);
        administrativeLicenseApplication.setCreatedate(new Date());
        if(StrUtil.isNotEmpty(administrativeLicenseApplicationModel.getKgrq())){
            administrativeLicenseApplication.setKgrq(DateUtil.date(Long.valueOf(administrativeLicenseApplicationModel.getKgrq())).toStringDefaultTimeZone());
        }

        if(StrUtil.isNotEmpty(administrativeLicenseApplicationModel.getJgrq())){
            administrativeLicenseApplication.setJgrq(DateUtil.date(Long.valueOf(administrativeLicenseApplicationModel.getJgrq())).toStringDefaultTimeZone());
        }
        JSONObject jsonObject = JSONUtil.parseObj(json);
        administrativeLicenseApplication.setDecisioninformation(jsonObject.getStr("decisionInformation"));
        //审批数据相关所有文件集合
        List<FileModel> fileModelList=new ArrayList<>();
        fileModelList.addAll(administrativeLicenseApplicationModel.getCertificate());
        fileModelList.addAll(administrativeLicenseApplicationModel.getSurveyMaterials());
        fileModelList.addAll(administrativeLicenseApplicationModel.getConstructionSchemeMaterials());

        //存储文件集合
        List<AdministrativeLicenseFiles> administrativeLicenseFilesList = new ArrayList<>();
        //判断是否有附件下载
        if (fileModelList.size()>0){
            for (FileModel fileModel: fileModelList) {
//                Console.log("调用附件信息接口：====="+getAdministrativeLicenseFileUrl);
                AdministrativeLicenseFiles downfile = downfile(administrativeLicenseApplicationModel, fileModel, getAdministrativeLicenseFileUrl, getAdministrativeLicenseFilePath);
                administrativeLicenseFilesList.add(downfile);
            }
        }
        //保存申请材料信息
        boolean result = this.saveOrUpdate(administrativeLicenseApplication);
        Console.log("路政行政许可申请书数据结果="+result);
        if (administrativeLicenseFilesList.size()>0){
//            System.out.println("附件数据====="+administrativeLicenseFilesList);
            boolean fileResult = administrativeLicenseFilesService.saveOrUpdateBatch(administrativeLicenseFilesList);
            Console.log("路政行政许可附件信息结果="+fileResult);
        }
    }

    @Override
    public void setJson(String json) {
        Date createDate= new Date();
        administrativeLicenseApplicationMapper.setJson(IdUtil.simpleUUID(),json,createDate);
    }

    @Override
    public void getJson() {
        List<JsonModel> jsonList= administrativeLicenseApplicationMapper.getJson();
        List ids=new ArrayList();
        for (JsonModel jsonModel:jsonList) {
//            System.out.println(jsonModel.getJson());
            String s = administrativeLicenseApplicationController.setAdministrativeLicenseApplication(jsonModel.getJson());
            if (s.equals("路政行政许可数据保存成功")){
                ids.add(jsonModel.getUuid());
                administrativeLicenseApplicationMapper.updateStatus(ids);
            }
        }
    }

    @Override
    public void updateAdministrativeLicenseApplication() {
        List<JsonModel> jsonList= administrativeLicenseApplicationMapper.getJson();
        List ids=new ArrayList();
        for (JsonModel jsonModel:jsonList) {
            String json = jsonModel.getJson();
            //路政审批许可数据获取文件流URL
            String getAdministrativeLicenseFileUrl = iSysConfigService.getValueforName("getAdministrativeLicenseFileUrl");

            //路政审批许可数据信息文件路径
            String getAdministrativeLicenseFilePath = iSysConfigService.getValueforName("getAdministrativeLicenseFilePath");
            AdministrativeLicenseApplicationModel administrativeLicenseApplicationModel = JSONUtil.toBean(json, AdministrativeLicenseApplicationModel.class);
            AdministrativeLicenseApplication administrativeLicenseApplication=new AdministrativeLicenseApplication();
            BeanUtil.copyProperties(administrativeLicenseApplicationModel, administrativeLicenseApplication);
            if(StrUtil.isNotEmpty(administrativeLicenseApplicationModel.getKgrq())){
                administrativeLicenseApplication.setKgrq(DateUtil.date(Long.valueOf(administrativeLicenseApplicationModel.getKgrq())).toStringDefaultTimeZone());
            }

            if(StrUtil.isNotEmpty(administrativeLicenseApplicationModel.getJgrq())){
                administrativeLicenseApplication.setJgrq(DateUtil.date(Long.valueOf(administrativeLicenseApplicationModel.getJgrq())).toStringDefaultTimeZone());
            }

            administrativeLicenseApplication.setCreatedate(new Date());
            JSONObject jsonObject = JSONUtil.parseObj(json);
            administrativeLicenseApplication.setDecisioninformation(jsonObject.getStr("decisionInformation"));

            boolean result = this.saveOrUpdate(administrativeLicenseApplication);
            Console.log("====================路政行政许可信息更新="+result);

            ids.add(jsonModel.getUuid());
            administrativeLicenseApplicationMapper.updateStatus(ids);
        }
    }


    /**
     * 下载路政行政许可申请书
     * @param model
     * @param fileModel
     * @param fileUrl
     * @param filepath
     * @return
     */
    public AdministrativeLicenseFiles downfile(AdministrativeLicenseApplicationModel model, FileModel fileModel ,
                                          String fileUrl, String filepath){
        filepath+="."+fileModel.getFiletype();
        Console.log("附件下载地址：====="+filepath);
//        //删除临时文件
        FileUtil.del(filepath);
        AdministrativeLicenseFiles files = new AdministrativeLicenseFiles();
            String url = fileUrl + fileModel.getFileid();
            //通过http下载文件
            long length = HttpUtil.downloadFile(url, FileUtil.file(filepath));
//            Console.log("超限__通行证文件length：" + length);
            //判断下载文件是否为空
            if(length==0){
                return null;
            }
            byte[] bytes = CommonUtils.File2byte(new File(filepath));
            files.setFileId(fileModel.getFileid());
            files.setSqbh(model.getSqbh());
            files.setFileType(fileModel.getFiletype());
            files.setFileName(fileModel.getFilename());
            files.setType("0");
            files.setFileBytes(bytes);
            files.setCreateDate(new Date());
        return files;
    }
}
