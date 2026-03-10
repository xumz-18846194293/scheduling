package com.bdsoft.bigScreenExtract.jsjb.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdptzbb;

import java.util.List;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDPTZBB(大屏-接诉即办-日支队平台指标表)】的数据库操作Service
* @createDate 2022-05-11 17:35:10
*/
public interface DpJsjbRzdptzbbService extends IService<DpJsjbRzdptzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdptzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetJsjbRzdptzbb();
}
