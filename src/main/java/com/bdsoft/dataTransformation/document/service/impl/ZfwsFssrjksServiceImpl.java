package com.bdsoft.dataTransformation.document.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.mapper.ZfwsFssrjksMapper;
import com.bdsoft.dataTransformation.document.service.IZfwsFssrjksService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.document.service.IZfwsJabgService;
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
import java.util.stream.Collectors;

/**
 * <p>
 * 执法文书_非税收入缴款书 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
@Service
@DS("slave_1")
public class ZfwsFssrjksServiceImpl extends ServiceImpl<ZfwsFssrjksMapper, ZfwsFssrjks> implements IZfwsFssrjksService {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsFssrjksService iZfwsFssrjksService;
    @Resource
    private ZfwsFssrjksMapper zfwsFssrjksMapper;
    @Autowired
    private ISysLogService iSysLogService;
    //入库文书相关——行政处罚缴款书数据
    @Override
    public void setZfwsFssrjksCData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库文书相关-行政处罚缴款书数据");
        log.setInterfaceNameUrl("/zfwsFssrjksC/setZfwsFssrjksCData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            TimeInterval timer = DateUtil.timer();
            List<ZfwsFssrjks> qzjZfwsFssrjksCData = frontService.getQzjZfwsFssrjksCData();
            List<ZfwsFssrjks> lcfZfwsFssrjksCData = oldPunishService.getLcfZfwsFssrjksCData();
            qzjZfwsFssrjksCData.addAll(lcfZfwsFssrjksCData);
            List<ZfwsFssrjks> fuseList = qzjZfwsFssrjksCData.stream().distinct().collect(Collectors.toList());
            List<ZfwsFssrjks> zfwsFssrjksList = new ArrayList<>();
            List<List<ZfwsFssrjks>> lists = new ArrayList<>();
            int count = 0;
            for (ZfwsFssrjks zfwsFssrjks : fuseList) {
                count++;
//            ZfwsJabg zfwsJabg = BeanUtil.fillBeanWithMap(map, new ZfwsJabg(), false);
                zfwsFssrjksList.add(zfwsFssrjks);
                if (zfwsFssrjksList.size() == 10000) {
                    lists.add(zfwsFssrjksList);
                    zfwsFssrjksList = new ArrayList<ZfwsFssrjks>();
                    Console.log("——导入文书相关_行政处罚缴款书数据——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfwsFssrjksList);
                    Console.log("——导入文书相关_行政处罚缴款书数据—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Boolean result = true;
//            this.deleteZfwsFssrjksCData();
            for ( List<ZfwsFssrjks> list : lists) {
                if (result) {
                    result = iZfwsFssrjksService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入文书相关_行政处罚缴款书数据——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入文书相关_行政处罚缴款书数据——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
            log.setContent("导入失败:"+e.getMessage()+e);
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
    public void deleteZfwsFssrjksCData() {
        zfwsFssrjksMapper.deleteZfwsFssrjksCData();
    }
}
