package com.bdsoft.qiAnAn.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.qiAnAn.mapper.GxsjsjMapper;
import com.bdsoft.qiAnAn.model.GxyhzgModel;
import com.bdsoft.qiAnAn.model.JcdGxxxModel;
import com.bdsoft.qiAnAn.model.JcdNrxxModel;
import com.bdsoft.qiAnAn.service.GxsjsjService;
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
@DS("slave_4")
public class GxsjsjServiceImpl implements GxsjsjService {

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;

    @Resource
    private GxsjsjMapper GxsjsjMapper;

    @Override
    public List<JcdGxxxModel> getJcdGxxx() {
        return GxsjsjMapper.getJcdGxxx(passageOfTimeUtil.passageOfTimeFive());
    }

    @Override
    public List<GxyhzgModel> getJcdGxyhzgxx() {
        return GxsjsjMapper.getJcdGxyhzgxx(passageOfTimeUtil.passageOfTimeSix());
    }

    @Override
    public List<JcdNrxxModel> getjcdNrxx() {
        if(DateUtil.today().equals("2023-09-18")){
            return GxsjsjMapper.getjcdNrxx("2023-09-18"+" 00:00:00","2023-09-18"+" 23:59:59");
        }else{
            return GxsjsjMapper.getjcdNrxx(passageOfTimeUtil.passageOfTimeSix()+" 00:00:00",passageOfTimeUtil.passageOfTimeSix()+" 23:59:59");
        }
    }

    @Override
    public List<Map> getJcjlxx() {
        return GxsjsjMapper.getJcjlxx(passageOfTimeUtil.passageOfTimeSix()+" 00:00:00",passageOfTimeUtil.passageOfTimeSix()+" 23:59:59");
    }

    @Override
    public List<JcdNrxxModel> getaaaa() {
        return GxsjsjMapper.getaaaa();
    }
}