package com.bdsoft.socket;

import cn.hutool.core.lang.Console;
import cn.hutool.core.util.CharsetUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.ISysCountService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.passengerAndDangerousCarGPS.service.CarGPSService;
import com.bdsoft.system.controller.SystemController;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.annotation.Resource;
import javax.servlet.ServletContextEvent;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

import static com.bdsoft.util.MyThreadUtil.MyexecutorService;

/* * @Title: UDPProcess
 * @Description: 基于UDP协议 的socket 线程进程
 * @author: 徐明志
 * @throws
 */
public class UDPProcess implements Runnable {
    private DatagramSocket socket;
    private DatagramPacket packet;
    private int MAX_UDP_DATA_SIZE;
    private ServletContextEvent sce;
    public static int udpcount =0;

    @Resource
    private CarGPSService carGPSService;


    public UDPProcess(ServletContextEvent sce, final DatagramSocket socket, final DatagramPacket packet, final int MAX_UDP_DATA_SIZE) throws Exception {
        //注入容器
        WebApplicationContextUtils.getRequiredWebApplicationContext(sce.getServletContext())
                .getAutowireCapableBeanFactory().autowireBean(this);//必须添加的代码

        //创建服务器端DatagramSocket，指定端口
        this.socket = socket;
        this.packet = packet;
        this.MAX_UDP_DATA_SIZE = MAX_UDP_DATA_SIZE;
        this.sce = sce;
    }

    @Override
    public void run() {
        while (true) {
            byte[] buffer = new byte[MAX_UDP_DATA_SIZE];
            packet = new DatagramPacket(buffer, buffer.length);
            try {
                socket.receive(packet);
                byte[] bufferdata = packet.getData();// 接收到的UDP信息，然后解码
                String datamsg = new String(bufferdata, CharsetUtil.UTF_8).trim();
//                Console.log("datamsg信息为======"+datamsg);
                if(datamsg!=null && !"".equals(datamsg)){
                    carGPSService.analysisCarGps(datamsg);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
