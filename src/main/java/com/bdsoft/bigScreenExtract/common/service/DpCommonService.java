package com.bdsoft.bigScreenExtract.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;

import java.util.List;

/**
* @author wzk
* @description 大屏公用service
* @createDate 2022-05-31 09:07:06
*/
public interface DpCommonService extends IService<DpSyNyzdzbb> {

    void doBeforeInsert();
}
