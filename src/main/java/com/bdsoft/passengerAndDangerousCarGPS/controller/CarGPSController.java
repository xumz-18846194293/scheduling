package com.bdsoft.passengerAndDangerousCarGPS.controller;


import cn.hutool.core.bean.BeanUtil;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.model.Coord;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.hbase.model.Track;
import io.netty.channel.Channel;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.filter.CompareFilter;
import org.apache.hadoop.hbase.filter.FilterList;
import org.apache.hadoop.hbase.filter.SingleColumnValueFilter;
import org.apache.hadoop.hbase.util.Bytes;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *  两客一危GPS数据控制层
 * @author 徐明志
 * @since 2022-03-10
 */
@RestController
@RequestMapping("/passDangCarGps")
public class CarGPSController {

}
