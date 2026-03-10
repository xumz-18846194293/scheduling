package com.bdsoft.dataTransformation.document.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.document.entity.ZfwsQlgzs;
import com.bdsoft.dataTransformation.document.entity.ZfwsXwbl;
import com.bdsoft.dataTransformation.document.mapper.ZfwsQlgzsMapper;
import com.bdsoft.dataTransformation.document.service.IZfwsQlgzsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.document.service.IZfwsXwblService;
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

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
@Service
@DS("slave_1")
public class ZfwsQlgzsServiceImpl extends ServiceImpl<ZfwsQlgzsMapper, ZfwsQlgzs> implements IZfwsQlgzsService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfwsQlgzsService iZfwsQlgzsService;

    @Autowired
    private ISysLogService iSysLogService;

    //入库执法文书——权利告知书数据
    @Override
    public void setZfwsQlgzsData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法文书权利告知书数据");
        log.setInterfaceNameUrl("/zfwsQlgzs/setZfwsQlgzsData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        TimeInterval timer = DateUtil.timer();
        List<ZfwsQlgzs> zfwsQlgzsData = frontService.getzfwsQlgzsData();
        List<ZfwsQlgzs> zfwsQlgzsList = new ArrayList<>();
        List<List<ZfwsQlgzs>> lists = new ArrayList<>();
        int count = 0;
//        for (ZfwsQlgzs zfwsQlgzs : zfwsQlgzsData) {
//            count++;
////            ZfwsQlgzs wfxwWfqx = BeanUtil.fillBeanWithMap(map, new ZfwsQlgzs(), false);
////            zfwsQlgzsList.add(wfxwWfqx);
//            if (zfwsQlgzsList.size() == 10000) {
//                lists.add(zfwsQlgzsList);
//                zfwsQlgzsList = new ArrayList<ZfwsQlgzs>();
//                Console.log("——导入入库执法文书——权利告知书数据信息——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
//            } else if (count == zfwsQlgzsData.size()) {
//                lists.add(zfwsQlgzsList);
//                Console.log("——导入入库执法文书——权利告知书数据信息—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
//            }
//        }
        Console.log("——导入入库执法文书——权利告知书数据信息——准备入库数据量" + zfwsQlgzsData.size());
        //保存或更新到数据库
        Boolean result = true;
//        for (List<ZfwsQlgzs> list : lists) {
            if (result) {
                result = iZfwsQlgzsService.saveOrUpdateBatch(zfwsQlgzsData, zfwsQlgzsData.size());
                Console.log("——导入入库执法文书——权利告知书数据信息——已导入数据" + zfwsQlgzsData.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
//        }
        if (result) {
            Console.log("——导入入库执法文书——权利告知书数据信息——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
        } else {
            Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setCreateTime(new Date());
        log.setEndTime(new Date());
        iSysLogService.save(log);
    }
}
