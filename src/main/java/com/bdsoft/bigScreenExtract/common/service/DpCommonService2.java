package com.bdsoft.bigScreenExtract.common.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;

/**
* @author wzk
* @description 大屏公用service2
* @createDate 2022-05-31 09:07:06
*/
public interface DpCommonService2 extends IService<DpSyNyzdzbb> {

    void doBeforeInsert();
}
