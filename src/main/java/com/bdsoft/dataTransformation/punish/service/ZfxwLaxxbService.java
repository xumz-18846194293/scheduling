package com.bdsoft.dataTransformation.punish.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.punish.entity.ZfxwLaxxb;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-10
 */
public interface ZfxwLaxxbService extends IService<ZfxwLaxxb> {

    void setzfxwLaxxbData();

    List<Map> getZfxwLaxxb();

    List<Map> getLcfRhData();

    List<Map> getWycZfxwLaxxb();

    //处罚非质检数据
    List<Map> getXxtZfxwLaxxb();

    List<Map> getWycRhData();

    List<Map> getXxtRhData();
    //立案信息表轨道系统数据
    List<Map> getGdZfxwLaxxb();
    //轨道融合数据
    List<Map> getGdRhData();

    void deleteData();
    //处罚质检数据
    List<Map> getXxtZfxwLaxxbZj();

    List<Map> getXxtZjRhData();

    int getLaxxbCount(String date);

    void setzfxwLaxxbDataWithDate(String startDate, String endDate);

    List<Map> getLcfRhDataWithDate(String startDate, String endDate);

    List<Map> getZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getWycRhDataWithDate(String startDate, String endDate);

    List<Map> getWycZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getXxtRhDataWithDate(String startDate, String endDate);

    List<Map> getXxtZfxwLaxxbWithDate(String startDate, String endDate);

    List<Map> getXxtZjRhDataWithDate(String startDate, String endDate);

    List<Map> getXxtZfxwLaxxbZjWithDate(String startDate, String endDate);

    List<Map> getLcfRhData(String lastUpdateTime);

    List<Map> getZfxwLaxxb(String lastUpdateTime);

    List<Map> getWycRhData(String lastUpdateTime);

    List<Map> getWycZfxwLaxxb(String lastUpdateTime);

    List<Map> getXxtRhData(String lastUpdateTime);

    List<Map> getXxtZjRhData(String lastUpdateTime);

    List<Map> getXxtZfxwLaxxbZj(String lastUpdateTime);

    List<Map> getGdRhData(String lastUpdateTime);

    List<Map> getXxtZfxwLaxxb(String lastUpdateTime);

    int contrastPunsihInfo(String startDate, String endDate);
}
