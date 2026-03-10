package com.bdsoft.hbase.service;

import cn.hutool.core.date.StopWatch;
import cn.hutool.core.util.ReflectUtil;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.Cell;
import org.apache.hadoop.hbase.HTableDescriptor;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.*;
import org.apache.hadoop.hbase.client.coprocessor.LongColumnInterpreter;
import org.apache.hadoop.hbase.filter.FirstKeyOnlyFilter;
import org.apache.hadoop.hbase.util.Bytes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.lang.reflect.Field;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @ClassName HBaseService
 * @Description TODO
 * @Author L
 * @Date Create by 2020/1/8
 */
public class HBaseService {
    private Logger log = LoggerFactory.getLogger(HBaseService.class);

    /**
     * 管理员可以做表以及数据的增删改查功能
     */
    private Admin admin = null;
    private Connection connection = null;

    public HBaseService(Configuration conf) {
        try {
//            connection = ConnectionFactory.createConnection(conf);
//            admin = connection.getAdmin();
        } catch (Exception e) {
            log.error("获取HBase连接失败!");
        }
    }

    /**
     * 创建表 create <table>, {NAME => <column family>, VERSIONS => <VERSIONS>}
     *
     * @param tableName
     * @param columnFamily
     * @return 是否创建成功
     */
    public boolean creatTable(String tableName, List<String> columnFamily) {
        try {
            //列族column family
            List<ColumnFamilyDescriptor> cfDesc = new ArrayList<>(columnFamily.size());
            columnFamily.forEach(cf -> {
                cfDesc.add(ColumnFamilyDescriptorBuilder.newBuilder(
                        Bytes.toBytes(cf)).build());
            });
            //表 table
            TableDescriptor tableDesc = TableDescriptorBuilder
                    .newBuilder(TableName.valueOf(tableName))
                    .setColumnFamilies(cfDesc).build();
            if (admin.tableExists(TableName.valueOf(tableName))) {
                log.debug("table Exists!");
            } else {
                admin.createTable(tableDesc);
                log.debug("create table Success!");
            }
        } catch (IOException e) {
            log.error(MessageFormat.format("创建表{0}失败", tableName), e);
            return false;
        } finally {
            close(admin, null, null);
        }
        return true;
    }

    /**
     * 查询所有表的表名
     *
     * @return 表名集合
     */
    public List<String> getAllTableNames() {
        List<String> result = new ArrayList<>();
        try {
            TableName[] tableNames = admin.listTableNames();
            for (TableName tableName : tableNames) {
                result.add(tableName.getNameAsString());
            }
        } catch (IOException e) {
            log.error("获取所有表的表名失败", e);
        } finally {
            close(admin, null, null);
        }
        return result;
    }

    /**
     * 遍历查询指定表中的所有数据
     *
     * @param tableName
     * @return
     */
    public Map<String, Map<String, String>> getResultScanner(String tableName) {
        Scan scan = new Scan();
        return this.queryData(tableName, scan);
    }

    public String deletetable(String tableName) throws IOException{
        String result;
        TableName table = TableName.valueOf(tableName);
        if(admin.tableExists(table)){
            admin.disableTable(table);
            admin.deleteTable(table);
            result = "========Table deleted=======";
            System.out.println("========Table deleted=======");
        }else{
            System.out.println("The table was not found!");
            result = "The table was not found!";
        }
        return result;
    }


    /**
     * 遍历查询指定表中的所有数据条数
     *
     * @param tablename
     * @return
     */
    public String rowCountByScanFilter(String tablename){
        long rowCount = 0;
        //计时
        StopWatch stopWatch = new StopWatch();
        try {
            stopWatch.start();
            //connection为类静态变量
            Table table = getTable(tablename);
            Scan scan = new Scan();
            //FirstKeyOnlyFilter只会取得每行数据的第一个kv，提高count速度
            scan.setFilter(new FirstKeyOnlyFilter());

            ResultScanner rs = table.getScanner(scan);
            for (Result result : rs) {
                rowCount += result.size();
            }
            stopWatch.stop();
//            System.out.println("RowCount: " + rowCount);
//            System.out.println("统计耗时：" +stopWatch.getTotalTimeMillis());
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return "RowCount: " + rowCount+"统计耗时：" +stopWatch.getTotalTimeMillis();
    }

    /**
     * 通过表名及过滤条件查询数据
     *
     * @param tableName
     * @param scan
     * @return
     */
    public Map<String, Map<String, String>> queryData(String tableName, Scan scan) {
        // <rowKey,对应的行数据>
        Map<String, Map<String, String>> result = new HashMap<>();
        ResultScanner rs = null;
        //获取表
        Table table = null;
        try {
            table = getTable(tableName);
            rs = table.getScanner(scan);
            for (Result r : rs) {
                // 每一行数据
                Map<String, String> columnMap = new HashMap<>();
                String rowKey = null;
                // 行键，列族和列限定符一起确定一个单元（Cell）
                for (Cell cell : r.listCells()) {
                    if (rowKey == null) {
                        rowKey = Bytes.toString(cell.getRowArray(), cell.getRowOffset(), cell.getRowLength());
                    }
                    columnMap.put(
                            //列限定符
                            Bytes.toString(cell.getQualifierArray(), cell.getQualifierOffset(), cell.getQualifierLength()),
                            //列族
                            Bytes.toString(cell.getValueArray(), cell.getValueOffset(), cell.getValueLength()));
                }
                if (rowKey != null) {
                    result.put(rowKey, columnMap);
                }
            }
        } catch (IOException e) {
            log.error(MessageFormat.format("遍历查询指定表中的所有数据失败,tableName:{0}", tableName), e);
        } finally {
            close(null, rs, table);
        }
        return result;
    }

    /**
     * 为表添加或者更新数据
     *
     * @param tableName
     * @param rowKey
     * @param familyName
     * @param columns
     * @param values
     */
    public void putData(String tableName, String rowKey, String familyName, String[] columns, String[] values) {
        Table table = null;
        try {
            table = getTable(tableName);
            putData(table, rowKey, tableName, familyName, columns, values);
        } catch (Exception e) {
            log.error(MessageFormat.format("为表添加 or 更新数据失败,tableName:{0},rowKey:{1},familyName:{2}", tableName, rowKey, familyName), e);
        } finally {
            close(null, null, table);
        }
    }

    private void putData(Table table, String rowKey, String tableName, String familyName, String[] columns, String[] values) {
        try {
            //设置rowkey
            Put put = new Put(Bytes.toBytes(rowKey));
            if (columns != null && values != null && columns.length == values.length) {
                for (int i = 0; i < columns.length; i++) {
                    if (columns[i] != null && values[i] != null) {
                        put.addColumn(Bytes.toBytes(familyName), Bytes.toBytes(columns[i]), Bytes.toBytes(values[i]));
                    } else {
                        throw new NullPointerException(MessageFormat.format(
                                "列名和列数据都不能为空,column:{0},value:{1}", columns[i], values[i]));
                    }
                }
            }
            table.put(put);
            log.debug("putData add or update data Success,rowKey:" + rowKey);
            table.close();
        } catch (Exception e) {
            log.error(MessageFormat.format(
                    "为表添加 or 更新数据失败,tableName:{0},rowKey:{1},familyName:{2}",
                    tableName, rowKey, familyName), e);
        }
    }

    /* * @Title: putListData
     * @Description: HBASE批量插入或更新数据
     * @param: [tableName, ObjList, familyName, tclass]
     * @return: void
     * @author: 徐明志
     * @throws
     */
    public int putListData(String tableName, List<?> ObjList, String familyName, Class<?> tclass, String fieldName) throws Exception {
        Table table = null;
        //构建数据集合
        List<Put> outlist = new ArrayList<>();
        //获取实体类字段
        Field[] fields = ReflectUtil.getFields(tclass);
        //构建HBASE 表
        table = getTable(tableName);

        //遍历对象集合
        for (Object obj : ObjList) {
            //构建 HBASE 数据行
            Put put = new Put(Bytes.toBytes(String.valueOf(ReflectUtil.getFieldValue(obj, fieldName))));
            //遍历 对象属性
            for (Field field : fields) {
                String column = field.getName();//获取属性名称
                String value = String.valueOf(ReflectUtil.getFieldValue(obj, field.getName()));//获取属性值
                put.addColumn(Bytes.toBytes(familyName), Bytes.toBytes(column), Bytes.toBytes(value));//数据行插入 列与 值
            }
            //数据集合 插入值
            outlist.add(put);
        }
        table.put(outlist);
        log.debug("HBASE 表:" + tableName + "插入或更新成功 成功数据条数：" + ObjList.size());
        table.close();
        return ObjList.size();
    }


    /**
     * 根据表名获取table
     *
     * @param tableName
     * @return
     * @throws IOException
     */
    private Table getTable(String tableName) throws IOException {
        return connection.getTable(TableName.valueOf(tableName));
    }

    /**
     * 关闭流
     *
     * @param admin
     * @param rs
     * @param table
     */
    private void close(Admin admin, ResultScanner rs, Table table) {
        if (admin != null) {
            try {
                admin.close();
            } catch (IOException e) {
                log.error("关闭Admin失败", e);
            }
        }
        if (rs != null) {
            rs.close();
        }
        if (table != null) {
            try {
                table.close();
            } catch (IOException e) {
                log.error("关闭Table失败", e);
            }
        }
    }

        /**
         * HBase快速计数统计
         * @param tableName
         * @param scan
         * @return
         */
    public long countOrdersInHBase(String tableName, Scan scan){
        long rowCount = 0;

        try {
            //计时
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            TableName name=TableName.valueOf(tableName);
            //connection为类静态变量
            Table table = connection.getTable(name);
            //FirstKeyOnlyFilter只会取得每行数据的第一个kv，提高count速度
//            scan.setFilter(new FirstKeyOnlyFilter());
            ResultScanner rs = table.getScanner(scan);
            for (Result result : rs) {
                rowCount += result.size();
            }
            stopWatch.stop();
            System.out.println("RowCount: " + rowCount);
            System.out.println("统计耗时：" +stopWatch.getTotalTimeMillis());
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return rowCount;
    }
}
