package com.bdsoft.dataTransformation.document.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfjds;
import com.bdsoft.dataTransformation.document.mapper.ZfwsJabgMapper;
import com.bdsoft.dataTransformation.document.service.IZfwsJabgService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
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
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-03
 */
@Service
@DS("slave_1")
public class ZfwsJabgServiceImpl extends ServiceImpl<ZfwsJabgMapper, ZfwsJabg> implements IZfwsJabgService {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsJabgService iZfwsJabgService;
    @Resource
    private ZfwsJabgMapper zfwsJabgMapper;
    @Autowired
    private ISysLogService iSysLogService;
    //入库结案报告相关数据（AP_DEV_JTW_DATA_ANALYSIS）
    @Override
    public void setZfwsJabgData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库结案报告相关数据");
        log.setInterfaceNameUrl("/zfwsJabg/setZfwsJabgData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            TimeInterval timer = DateUtil.timer();
            List<ZfwsJabg> qzjZfwsJabgData = frontService.getQzjZfwsJabgData();
            List<ZfwsJabg> lcfZfwsJabgData = oldPunishService.getLcfZfwsJabgData();
            qzjZfwsJabgData.addAll(lcfZfwsJabgData);
            List<ZfwsJabg> fuseList = qzjZfwsJabgData.stream().distinct().collect(Collectors.toList());
            List<ZfwsJabg> zfwsJabgList = new ArrayList<>();
            List<List<ZfwsJabg>> lists = new ArrayList<>();
            int count = 0;
            for (ZfwsJabg zfwsJabg : fuseList) {
                count++;
//            ZfwsJabg zfwsJabg = BeanUtil.fillBeanWithMap(map, new ZfwsJabg(), false);
                zfwsJabgList.add(zfwsJabg);
                if (zfwsJabgList.size() == 10000) {
                    lists.add(zfwsJabgList);
                    zfwsJabgList = new ArrayList<ZfwsJabg>();
                    Console.log("——导入文书相关_结案报告信息——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfwsJabgList);
                    Console.log("——导入文书相关_结案报告信息—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
//            this.deleteZfwsJabgData();
            Boolean result = true;
            for ( List<ZfwsJabg> list : lists) {
                if (result) {
                    result = iZfwsJabgService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入文书相关_结案报告信息——已导入数据" + fuseList.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入文书相关_结案报告信息——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setDataCount(count);
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setCode(ResultEnum.FAIL.getCode());
                log.setDataCount(0);
            }

        }catch (Exception e){
            log.setContent("导入失败："+e.getMessage()+e);
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            e.printStackTrace();
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }

    }

    @Override
    public void deleteZfwsJabgData() {
        zfwsJabgMapper.deleteZfwsJabgData();
    }

}
