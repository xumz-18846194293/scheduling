package com.bdsoft.hbase.factory;

import com.bdsoft.util.CommonUtils;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.HConstants;

/**
 * HBase配置Configuration
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName HBaseConfigFactory.java
 * @createTime 2022年06月02日 10:03:00
 */
public class HBaseConfigFactory {
    private static String isWindows = CommonUtils.getCommonConfig("hbase.isWindows");

    private static String nodeParent = CommonUtils.getCommonConfig("hbase.nodeParent");

    private static String zkAddress = CommonUtils.getCommonConfig("hbase.zkAddress");

    public static final Configuration getHBaseConfiguration(){
        if("true".equals(isWindows)){
            //设置临时的hadoop环境变量，之后程序会去这个目录下的\bin目录下找winutils.exe工具，windows连接hadoop时会用到
            System.setProperty("hadoop.home.dir", "D:\\hadoop\\hadoop-common-2.2.0-bin-master");
        }
        //执行此步时，会去resources目录下找相应的配置文件，例如hbase-site.xml
        Configuration configuration = HBaseConfiguration.create();
        configuration.set(HConstants.ZOOKEEPER_QUORUM, zkAddress);
        configuration.set(HConstants.ZOOKEEPER_ZNODE_PARENT, nodeParent);
        return configuration;
    }
}
