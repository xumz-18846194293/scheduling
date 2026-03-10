package com.bdsoft.sharedinterface.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.sharedinterface.entity.AfabCzPersonPhoto;
import com.bdsoft.sharedinterface.mapper.AfabCzPersonPhotoMapper;
import com.bdsoft.sharedinterface.model.TaxiInformationModel;
import com.bdsoft.sharedinterface.service.AfabCzPersonPhotoService;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2022-06-27
 */
@Service
@DS("master")
public class AfabCzPersonPhotoServiceImpl extends ServiceImpl<AfabCzPersonPhotoMapper, AfabCzPersonPhoto> implements AfabCzPersonPhotoService {

    @Resource
    private AfabCzPersonPhotoMapper afab10CzPersonPhotoMapper;

    /**
     * 查询巡游车从业人员照片根据身份证号
     * @ param idCard
     * @ return
     */
    @Override
    public ResultData getPhotoById(String idCard) {
        ResultData resultData = new ResultData();
        if (StrUtil.isEmpty(idCard)){
            resultData.setCode(ResultEnum.FAIL.getCode());
            resultData.setMessage("身份证号不能为空");
            return resultData;
        }
        TaxiInformationModel taxiInformationModel = afab10CzPersonPhotoMapper.getPhotoById(idCard);
        if(taxiInformationModel!=null && taxiInformationModel.getPhoto()!=null){
            return new ResultData(Base64.encode(new ByteArrayInputStream(taxiInformationModel.getPhoto())),"查询成功");
        }else{
            return new ResultData("无数据");
        }
    }
}
