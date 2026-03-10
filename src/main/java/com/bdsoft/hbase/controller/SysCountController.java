package com.bdsoft.hbase.controller;


import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.ISysCountService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 * 系统计数表 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-18
 */
@RestController
@RequestMapping("/sysCount")
public class SysCountController {

}