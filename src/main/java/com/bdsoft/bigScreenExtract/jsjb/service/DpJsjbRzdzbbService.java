package com.bdsoft.bigScreenExtract.jsjb.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdzbb;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDZBB(大屏-接诉即办-日支队平台指标表)】的数据库操作Service
* @createDate 2022-05-11 09:42:17
*/
public interface DpJsjbRzdzbbService extends IService<DpJsjbRzdzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetJsjbRzdzbb();
}
