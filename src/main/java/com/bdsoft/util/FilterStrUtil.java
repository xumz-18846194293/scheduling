package com.bdsoft.util;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;

import java.util.regex.Matcher;

import java.util.regex.Pattern;
/**
 *  字符串过滤工具类
 * @author 徐明志
 * @version 1.0.0
 * @ClassName FilterStrUtil.java
 * @createTime 2022年06月30日 10:03:00
 */
public class FilterStrUtil {


    /**
     * 过滤字母
     * @param alphabet
     * @return
     */

    public static String filterAlphabet(String alphabet){
        return alphabet.replaceAll("[A-Za-z]", "");

    }

    /**
     * 过滤数字
     * @param digital
     * @return
     */

    public static String filterDigital(String digital){
        return digital.replaceAll("[0-9]", "");

    }

    /**
     * 过滤汉字
     * @param chin
     * @return
     */

    public static String filterChinese(String chin){
        return chin.replaceAll("[\\u4e00-\\u9fa5]", "");

    }

    /**
     * 过滤 字母、数字、汉字
     * @param character
     * @return

     */

    public static String filterAll(String character){
        return character.replaceAll("[a-zA-Z0-9\\u4e00-\\u9fa5]", "");

    }

}
