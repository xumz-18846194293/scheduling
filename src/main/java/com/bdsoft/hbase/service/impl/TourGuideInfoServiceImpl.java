package com.bdsoft.hbase.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.hbase.entity.TourGuideInfo;
import com.bdsoft.hbase.mapper.TourGuideInfoMapper;
import com.bdsoft.hbase.service.ITourGuideInfoService;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <p>
 * 系统计数表 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-18
 */
@Service
public class TourGuideInfoServiceImpl extends ServiceImpl<TourGuideInfoMapper, TourGuideInfo> implements ITourGuideInfoService {

}
