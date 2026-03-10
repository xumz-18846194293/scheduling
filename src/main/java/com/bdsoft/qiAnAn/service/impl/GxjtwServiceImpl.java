package com.bdsoft.qiAnAn.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.bdsoft.qiAnAn.mapper.GxjtwMapper;
import com.bdsoft.qiAnAn.model.JcdxxModel;
import com.bdsoft.qiAnAn.service.GxjtwService;
import com.bdsoft.util.PassageOfTimeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.service.impl
 * @Author: lyc
 * @CreateTime: 2023-08-31  18:03
 * @Description: TODO
 * @Version: 1.0
 */
@Service
public class GxjtwServiceImpl implements GxjtwService {

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;


    @Resource
    private GxjtwMapper gxjtwMapper;

    @Override
    public List<JcdxxModel> getJcdxx(String startDateStr, String endDateStr) {
        if(DateUtil.today().equals("2023-09-18")){
            return gxjtwMapper.getJcdxx("2023-09-18"+" 00:00:00","2023-09-18"+" 23:59:59");
        }else if(StrUtil.isNotBlank(startDateStr) && StrUtil.isNotBlank(endDateStr)){
            return gxjtwMapper.getJcdxx(startDateStr+" 00:00:00","endDateStr"+" 23:59:59");
        }else{
            return gxjtwMapper.getJcdxx(passageOfTimeUtil.passageOfTimeSix()+" 00:00:00",passageOfTimeUtil.passageOfTimeSix()+" 23:59:59");
        }

    }

}
