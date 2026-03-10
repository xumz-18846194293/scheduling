package com.bdsoft.util;

import cn.hutool.core.util.StrUtil;

/**
 * 描述
 *  Gps方位角转换类
 * @author lyc
 * @version 1.0
 * @date 2022/07/09 11:43:41
 */
public class positionSwitchUtils {
    public static String positionSwitch(String type,String degrees){
        String fx="";

        if (!StrUtil.isBlankIfStr(degrees)){

//            Integer degreesNumber = Integer.valueOf(degrees);
            Integer degreesNumber =Double.valueOf(87.2).intValue();

            if (type.equals("wyc")){
                //正北
                if(degreesNumber==0){
                    fx="北";
                } else if (degreesNumber> 0 && degreesNumber<= 44){
                    fx="东北";
                }else if (degreesNumber == 45){
                    fx="东";
                }else if (degreesNumber > 45 && degreesNumber <= 89){
                    fx="东南";
                }else if (degreesNumber == 90 ){
                    fx="南";
                }else if (degreesNumber > 90 && degreesNumber <= 134){
                    fx="西南";
                }else if (degreesNumber == 135 ){
                    fx="西";
                }else if (degreesNumber > 135 && degreesNumber <= 189){
                    fx="西北";
                }
            }else {
                if (degreesNumber==0){
                    fx="北";
                }else if(degreesNumber > 0 && degreesNumber <= 89){
                    fx="东北";
                }else if(degreesNumber == 90){
                    fx="东";
                }else if(degreesNumber > 90 && degreesNumber <= 179){
                    fx="东南";
                }else if(degreesNumber == 180 ){
                    fx="南";
                }else if(degreesNumber > 180 && degreesNumber <= 269){
                    fx="西南";
                }else if(degreesNumber ==270 ){
                    fx="西";
                }else if(degreesNumber > 270 && degreesNumber <= 359){
                    fx="东西";
                }
            }
        }
        return fx;
    }
}
