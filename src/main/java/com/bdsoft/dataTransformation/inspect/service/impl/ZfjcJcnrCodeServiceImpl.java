package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcblry;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcnrCode;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcnrCodeMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcblryService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcnrCodeService;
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
 * @since 2022-11-28
 */
@Service
@DS("slave_1")
public class ZfjcJcnrCodeServiceImpl extends ServiceImpl<ZfjcJcnrCodeMapper, ZfjcJcnrCode> implements IZfjcJcnrCodeService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfjcJcnrCodeService iZfjcJcnrCodeService;

    @Autowired
    public ISysLogService iSysLogService;
    @Resource
    private ZfjcJcnrCodeMapper zfjcJcnrCodeMapper;

    //入库执法检查_检查内容代码数据
    @Override
    public void setzfjcJcnrCodeData() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-检查内容代码数据");
        log.setInterfaceNameUrl("/zfjcJcnrCode/setzfjcJcnrCodeData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        List<Map> zfjcJcnrCodeData = frontService.getzfjcJcnrCodeData();
        List<ZfjcJcnrCode> zfjcJcnrCodeList=new ArrayList<>();
        List<List<ZfjcJcnrCode>> lists=new ArrayList<>();
        int count = 0;
        for (Map map:zfjcJcnrCodeData) {
            count++;
            ZfjcJcnrCode zfjcJcnrCode = BeanUtil.fillBeanWithMap(map, new ZfjcJcnrCode(), false);
            zfjcJcnrCodeList.add(zfjcJcnrCode);
            if (zfjcJcnrCodeList.size() == 10000) {
                lists.add(zfjcJcnrCodeList);
                zfjcJcnrCodeList = new ArrayList<ZfjcJcnrCode>();
                Console.log("——导入执法检查_检查内容代码信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == zfjcJcnrCodeData.size()) {
                lists.add(zfjcJcnrCodeList);
                Console.log("——导入执法检查_检查内容代码信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入执法检查_检查内容代码信息——准备入库数据量" + count);
        //保存或更新到数据库
        Boolean result = true;
        this.deleteZfjcJcnrCode();
        for (List<ZfjcJcnrCode> list : lists) {
            if (result) {
                result = iZfjcJcnrCodeService.saveBatch(list, list.size());
                Console.log("——导入执法检查_检查内容代码信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入执法检查_检查内容代码信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
    }

    @Override
    public void deleteZfjcJcnrCode() {
        zfjcJcnrCodeMapper.deleteZfjcJcnrCode();
    }
}
