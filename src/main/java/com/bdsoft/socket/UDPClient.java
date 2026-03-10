package com.bdsoft.socket;


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {
    public static void main(String[] args) throws IOException {
        //定义服务器的地址，端口号，数据
        InetAddress address = InetAddress.getByName("localhost");
        int port = 8081;
        String datastr = "LKYW,京B26138,2,LKYW,2022-07-27 16:38:21,116.298658,39.921477,19,19,0,1,1,1,0,165" +
                "\nHY,京ALB775,2,HY,2022-07-27 16:38:20,117.575246,40.092728,1,2,0,0,1,1,0,253";
        byte[] data = (datastr).getBytes();//将字符串转换为字节数组
        //创建数据报
        DatagramPacket packet = new DatagramPacket(data, data.length, address, port);
        //创建DatagramSocket，实现数据发送和接收
        DatagramSocket socket = new DatagramSocket();
        //向服务器端发送数据报
        socket.send(packet);
        System.out.println("发送成功 ");
//        //接收服务器响应数据
//        byte[] data2 = new byte[1024];
//        DatagramPacket packet2 = new DatagramPacket(data2, data2.length);
//        socket.receive(packet2);
//        String info = new String(data2, 0, packet2.getLength());
//        System.out.println("我是客户端，服务器说："+info);
        socket.close();
    }
}
