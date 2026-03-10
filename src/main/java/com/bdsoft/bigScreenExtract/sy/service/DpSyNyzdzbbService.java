package com.bdsoft.bigScreenExtract.sy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;

/**
* @author pc
* @description 针对表【DP_SY_NYZDZBB(大屏首页-大屏-首页-年或月支队指标表)】的数据库操作Service
* @createDate 2022-06-23 15:11:41
*/
public interface DpSyNyzdzbbService extends IService<DpSyNyzdzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteSyNyzdzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetSyNyzdzbb();
}
