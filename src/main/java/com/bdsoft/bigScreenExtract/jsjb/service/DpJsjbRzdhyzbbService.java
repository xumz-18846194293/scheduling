package com.bdsoft.bigScreenExtract.jsjb.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdhyzbb;

import java.util.List;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDHYZBB(大屏-接诉即办-日支队行业指标表)】的数据库操作Service
* @createDate 2022-05-11 09:54:44
*/
public interface DpJsjbRzdhyzbbService extends IService<DpJsjbRzdhyzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdhyzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetJsjbRzdhyzbb();
}
