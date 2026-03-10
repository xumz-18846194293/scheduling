package com.bdsoft.dataTransformation.other.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import com.bdsoft.dataTransformation.other.mapper.YsjCzYhMapper;
import com.bdsoft.dataTransformation.other.service.ITleisMviewParkCar1Service;
import com.bdsoft.dataTransformation.other.service.IYsjCzYhService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@Service
@DS("slave_1")
public class YsjCzYhServiceImpl extends ServiceImpl<YsjCzYhMapper, YsjCzYh> implements IYsjCzYhService {
    @Autowired
    private IYsjCzYhService iYsjCzYhService;
    @Autowired
    private IOldPunishService iOldPunishService;
    @Resource
    private YsjCzYhMapper ysjCzYhMapper;
    @Autowired
    private ISysLogService iSysLogService;
    @Override
    public void setYsjCzYhData() {
        try {
            TimeInterval timer = DateUtil.timer();
            SysLog log = new SysLog();
            log.setInterfaceName("入库出租汽车企业信息");
            log.setInterfaceNameUrl("/ysjCzYh/setYsjCzYhData");
            log.setType("服务器实时对接");
            log.setStartTime(new Date());
            List<YsjCzYh> ysjCzYhData = iOldPunishService.getYsjCzYhData();
            List<YsjCzYh> ysjCzYhList=new ArrayList<>();
            List<List<YsjCzYh>> lists=new ArrayList<>();
            int count = 0;
            for (YsjCzYh ysjCzYh:ysjCzYhData) {
                count++;
//            YsjCzYh ysjCzYh = BeanUtil.fillBeanWithMap(map, new YsjCzYh(), false);
                ysjCzYhList.add(ysjCzYh);
                if (ysjCzYhList.size() == 10000) {
                    lists.add(ysjCzYhList);
                    ysjCzYhList = new ArrayList<YsjCzYh>();
                    Console.log("——导入出粗_YSJ_CZ_YH表数据——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == ysjCzYhData.size()) {
                    lists.add(ysjCzYhList);
                    Console.log("——导入出粗_YSJ_CZ_YH表数据—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入出粗_YSJ_CZ_YH表数据——准备入库数据量" + count);
//        this.deleteYsjCzYhData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<YsjCzYh> list : lists) {
                if (result) {
                    result = iYsjCzYhService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入出粗_YSJ_CZ_YH表数据——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入出粗_YSJ_CZ_YH表数据——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void deleteYsjCzYhData() {
        ysjCzYhMapper.deleteYsjCzYhData();
    }
}
