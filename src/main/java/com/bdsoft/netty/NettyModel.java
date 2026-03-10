package com.bdsoft.netty;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;

import java.util.List;

/**
 * @version V1.0
 * @Title: NettyModel
 * @Package com.bdsoft.netty
 * @Description: 描述
 * @author: 徐明志
 * @date: 2022/3/18 18:11
 * @Copyright:
 */
public class NettyModel {
    String InterfaceType;
    List<?> dataList;

    public String getInterfaceType() {
        return InterfaceType;
    }

    public void setInterfaceType(String interfaceType) {
        InterfaceType = interfaceType;
    }

    public List<?> getDataList(Class objclass) {
        if(isJsonArray(dataList)){
            return JSONUtil.toList(dataList.toString(),objclass);
        }else{
            return dataList;
        }
    }

    public void setDataList(List<?> dataList) {
        this.dataList = dataList;
    }

    public static boolean isJsonArray(Object obj) {
        String content = obj.toString();
        try {
            JSONArray.parseArray(content);
            if (content.startsWith("[")) {
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }
}
