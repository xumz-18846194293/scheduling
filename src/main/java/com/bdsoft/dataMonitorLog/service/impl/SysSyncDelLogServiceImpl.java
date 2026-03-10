package com.bdsoft.dataMonitorLog.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.bdsoft.dataMonitorLog.entity.SysSyncDelLog;
import com.bdsoft.dataMonitorLog.mapper.SysSyncDelLogMapper;
import com.bdsoft.dataMonitorLog.service.DeleteDataService;
import com.bdsoft.dataMonitorLog.service.DeleteFxypService;
import com.bdsoft.dataMonitorLog.service.ISysSyncDelLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 各包推送数据到前置机需删除记录日志表 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-27
 */
@Service
public class SysSyncDelLogServiceImpl extends ServiceImpl<SysSyncDelLogMapper, SysSyncDelLog> implements ISysSyncDelLogService {

    @Resource
    private SysSyncDelLogMapper sysSyncDelLogMapper;
    @Autowired
    private DeleteDataService deleteDataService;

    @Resource
    private DeleteFxypService deleteFxypService;

    @Autowired
    private ISysLogService iSysLogService;

    /*
     * @description: 查询删除各包推送数据到前置机需删除记录数据
     * @author: lyc
     * @date: 2022/12/27 17:14
     * @param:
     * @return:
     **/
    @Override
    public List<SysSyncDelLog> delSysSyncDelLogData() {
        //扫描推送日志检测表获取需要删除表数据
        List<SysSyncDelLog> sysSyncDelLogData = sysSyncDelLogMapper.getSysSyncDelLogData();

        for (SysSyncDelLog sysSyncDelLog:sysSyncDelLogData) {
            //表名
            String tableName = sysSyncDelLog.getDataSource();
            //主键字段名
            String idColumn = sysSyncDelLog.getDataColumn();
            sysSyncDelLog.getUuid();
            String idList = sysSyncDelLog.getIdList();
            String[] split = idList.split(",");
            //主键集合
            List<String> list = new ArrayList<>(Arrays.asList(split));
            System.out.println("split:"+split);
            System.out.println("Id集合list:"+list);
            //删除前置机表数据
            deleteDataService.deleteData(tableName,idColumn,list);
            if (".ZFXW_LAXX".equals(tableName.substring(tableName.indexOf(".")))){
                tableName="PUNISH_CASE_INFO";
                idColumn="case_num";
                //删除中间表
                deleteFxypService.deleteData("ZFXW_LAXXB","case_num",list);
            }
            //删除分析研判宽表数据
            deleteFxypService.deleteData(tableName,idColumn,list);
            //修改日志表是否删除状态为已删除
            SysSyncDelLog log=new SysSyncDelLog();
            log.setUuid(sysSyncDelLog.getUuid());
            log.setIsDelete("1");
            sysSyncDelLogMapper.updateById(log);
        }
        return sysSyncDelLogData;
    }

    public static void main(String[] args) {
        String tableName = "Gxsjsj.ZFXW_LAXX";
        System.out.println(tableName.substring(tableName.indexOf(".")));
        if (tableName.substring(tableName.indexOf(".")).equals(".ZFXW_LAXX")){
            tableName="PUNISH_CASE_INFO";
        }
        System.out.println(tableName);
    }
}
