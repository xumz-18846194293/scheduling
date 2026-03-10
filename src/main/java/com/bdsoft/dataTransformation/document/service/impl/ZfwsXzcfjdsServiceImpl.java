package com.bdsoft.dataTransformation.document.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsXwbl;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfjds;
import com.bdsoft.dataTransformation.document.mapper.ZfwsXzcfjdsMapper;
import com.bdsoft.dataTransformation.document.service.IZfwsXzcfjdsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 * 行政处罚决定书（前置机数据与老处罚数据融合输出）
 * @author 刘雨晨
 * @since 2022-12-02
 */
@Service
@DS("slave_1")
public class ZfwsXzcfjdsServiceImpl extends ServiceImpl<ZfwsXzcfjdsMapper, ZfwsXzcfjds> implements IZfwsXzcfjdsService {
    //注入前置机service层
    @Autowired
    private FrontService frontService;
   // 注入老处罚service层
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsXzcfjdsService iZfwsXzcfjdsService;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setZfwsXzcfjdsData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("融合老处罚+前置机数据入达梦库(AP_DEV_JTW_DATA_ANALYSIS)");
        log.setInterfaceNameUrl("/zfwsXzcfjds/setZfwsXzcfjdsData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> qzjData = frontService.getQzjData();
        List<Map> lcfData = oldPunishService.getLcfData();
        lcfData.addAll(qzjData);
        List<Map> fuseList = lcfData.stream().distinct().collect(Collectors.toList());
        List<ZfwsXzcfjds> zfwsXzcfjdsList = new ArrayList<>();
        List<List<ZfwsXzcfjds>> lists = new ArrayList<>();
        int count = 0;
        for (Map map : fuseList) {
            count++;
            ZfwsXzcfjds zfwsXzcfjds = BeanUtil.fillBeanWithMap(map, new ZfwsXzcfjds(), false);
            zfwsXzcfjdsList.add(zfwsXzcfjds);
            if (zfwsXzcfjdsList.size() == 10000) {
                lists.add(zfwsXzcfjdsList);
                zfwsXzcfjdsList = new ArrayList<ZfwsXzcfjds>();
                Console.log("——导入行政处罚决定书信息——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == fuseList.size()) {
                lists.add(zfwsXzcfjdsList);
                Console.log("——导入行政处罚决定书信息—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Boolean result = true;
        for ( List<ZfwsXzcfjds> list : lists) {
            if (result) {
                result = iZfwsXzcfjdsService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入行政处罚决定书信息——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入行政处罚决定书信息——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
        } else {
            Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setEndTime(new Date());
        log.setEndTime(new Date());
        iSysLogService.save(log);
    }
}
