package com.bdsoft.bigScreenExtract.common.utils;

import com.bdsoft.bigScreenExtract.fzjd.constants.DpFzjdConstant;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName BigScreenCommonUtil.java
 * @createTime 2022年05月31日 19:49:00
 */
public class BigScreenCommonUtil {

    /**
     * 获取需要更新的年份
     * @Author: wzk
     * @Date: 2022-5-31 19:24
     * @return: java.util.List<java.lang.Integer>
     **/
    public static List<Integer> getUpdateYears(){
        Calendar calendar = Calendar.getInstance();
        //获取当前年
        Integer year = calendar.get(Calendar.YEAR);
        List<Integer> yearList = new ArrayList<>();
        // 取最近几年
        for (int i = 0; i < DpFzjdConstant.LASTED_YEAR_NUM; i++){
            yearList.add(year-i);
        }
        return yearList;
    }
}
