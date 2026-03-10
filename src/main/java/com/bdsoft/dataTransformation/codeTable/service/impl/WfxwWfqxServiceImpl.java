package com.bdsoft.dataTransformation.codeTable.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.entity.WfxwWfqx;
import com.bdsoft.dataTransformation.codeTable.mapper.WfxwWfqxMapper;
import com.bdsoft.dataTransformation.codeTable.service.IWfxwWfqxService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcFyjcjg;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcFyjcjgService;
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
public class WfxwWfqxServiceImpl extends ServiceImpl<WfxwWfqxMapper, WfxwWfqx> implements IWfxwWfqxService {
    @Autowired
    private FrontService frontService;

    @Autowired
    private IWfxwWfqxService iWfxwWfqxService;

    @Autowired
    public ISysLogService iSysLogService;
    @Resource
    private WfxwWfqxMapper wfxwWfqxMapper;
    @Override
    public void setWfxwWfqxData() {
        try {
            TimeInterval timer = DateUtil.timer();
            SysLog log = new SysLog();
            log.setInterfaceName("入库违法行为-违法情形数据");
            log.setInterfaceNameUrl("/wfxwWfqx/setWfxwWfqxData");
            log.setType("服务器实时对接");
            log.setStartTime(new Date());
            List<Map> wfxwWfqxData = frontService.getWfxwWfqxData();
            List<WfxwWfqx> wfxwWfqxList=new ArrayList<>();
            List<List<WfxwWfqx>> lists=new ArrayList<>();
            int count = 0;
            for (Map map:wfxwWfqxData) {
                count++;
                WfxwWfqx wfxwWfqx = BeanUtil.fillBeanWithMap(map, new WfxwWfqx(), false);
                if (wfxwWfqx.getHylbCode().equals("GLCW")){
                    wfxwWfqx.setHylbCode("GLCQWH");
                }
                if (wfxwWfqx.getHylbCode().equals("DLYF")){
                    wfxwWfqx.setHylbCode("DLYFFW");
                }
                wfxwWfqxList.add(wfxwWfqx);
                if (wfxwWfqxList.size() == 10000) {
                    lists.add(wfxwWfqxList);
                    wfxwWfqxList = new ArrayList<WfxwWfqx>();
                    Console.log("——导入违法行为_违法情形结果信息——遍历数据数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == wfxwWfqxData.size()) {
                    lists.add(wfxwWfqxList);
                    Console.log("——导入违法行为_违法情形结果信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }            Console.log("——导入违法行为_违法情形结果信息——准备入库数据量" + count);
            //保存或更新到数据库
            Boolean result = true;
            this.delWfxwWfqxData();
            for (List<WfxwWfqx> list : lists) {
                if (result) {
                    result = iWfxwWfqxService.saveBatch(list, list.size());
                    Console.log("——导入违法行为_违法情形结果信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入违法行为_违法情形结果信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setDataCount(count);
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setCode(ResultEnum.FAIL.getCode());
                log.setDataCount(0);
            }
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @Override
    public void delWfxwWfqxData() {
        wfxwWfqxMapper.delWfxwWfqxData();
    }

    @Override
    public List<Map> getWfxwWfqx() {
        return wfxwWfqxMapper.getWfxwWfqx();
    }
}
