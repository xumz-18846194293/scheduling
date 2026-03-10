package com.bdsoft.socket;
import cn.hutool.core.lang.Console;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.MyThreadUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Date;

import static com.bdsoft.util.MyThreadUtil.MyexecutorService;


/* * @Title: UDPSocketServer
 * @Description: 基于UDP协议 创建的socket 服务
 * @author: 徐明志
 * @throws
 */
//@Component
public class UDPSocketServer implements ServletContextListener {

    //传输包最大长度
    public int MAX_UDP_DATA_SIZE = Integer.valueOf(CommonUtils.getCommonConfig("udpsocket.max-data-size"));

    //服务端口号
    public  int UDP_PORT = Integer.valueOf(CommonUtils.getCommonConfig("udpsocket.prot"));

    //数据报
    public DatagramPacket packet;

    //Socket
    public DatagramSocket socket;

    @Resource
    public ISysLogService iSysLogService;


    /* * @Title: contextInitialized
     * @Description:  当容器启动的时调用
     * @param: [sce]
     * @return: void
     * @author: 徐明志
     * @throws
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        //初始化线程池
        MyThreadUtil myThreadUtil = new MyThreadUtil();
        SysLog sysLog = new SysLog();
        sysLog.setInterfaceName("UDP_WEBSOCKET");
        sysLog.setStartTime(new Date());
        sysLog.setType("内部系统");
        try {
            this.socket = new DatagramSocket(UDP_PORT);
            // 启动一个线程，监听UDP数据报
            MyexecutorService.execute(new UDPProcess(sce,socket,packet,MAX_UDP_DATA_SIZE));
            sysLog.setContent("UDP_WEBSOCKET启动成功，类名：UDPSocketServer");
            sysLog.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("UDP_WEBSOCKET启动成功，port="+UDP_PORT);
        } catch (Exception e) {
            e.printStackTrace();
            sysLog.setCode(ResultEnum.FAIL.getCode());
            sysLog.setContent("UDP_WEBSOCKET启动失败，类名：UDPSocketServer   e:"+ e.getMessage() );
            Console.log("UDP_WEBSOCKET启动失败，类名：UDPSocketServer   e:"+ e.getMessage());
        }
        sysLog.setCreateTime(new Date());
        sysLog.setEndTime(new Date());
        iSysLogService.save(sysLog);
    }

    /* * @Title: contextDestroyed
     * @Description:@WebListener 销毁
     * @param: [sce]
     * @return: void
     * @author: 徐明志
     * @throws
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        SysLog sysLog = new SysLog();
        sysLog.setInterfaceName("UDP_WEBSOCKET");
        sysLog.setInterfaceNameUrl("");
        sysLog.setCreateTime(new Date());
        sysLog.setContent("UDP_WEBSOCKET 程序异常UDPListener销毁");
        Console.log("UDP_WEBSOCKET 程序异常UDPListener销毁");
        iSysLogService.save(sysLog);
    }

}