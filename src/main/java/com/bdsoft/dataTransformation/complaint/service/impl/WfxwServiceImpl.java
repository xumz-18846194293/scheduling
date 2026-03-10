package com.bdsoft.dataTransformation.complaint.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.complaint.entity.Wfxw;
import com.bdsoft.dataTransformation.complaint.service.WfxwService;
import com.bdsoft.dataTransformation.complaint.mapper.WfxwMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【WFXW】的数据库操作Service实现
* @createDate 2022-11-30 10:23:30
*/
@Service
@DS("slave_1")
public class WfxwServiceImpl extends ServiceImpl<WfxwMapper, Wfxw>
    implements WfxwService{

}




