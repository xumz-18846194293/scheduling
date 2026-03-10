package com.bdsoft.netty;

/**
 * @version V1.0
 * @Title: ClientByNetty
 * @Package com.bdsoft.netty
 * @Description: 描述
 * @author: 徐明志
 * @date: 2022/3/14 10:48
 * @Copyright:
 */

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import io.netty.handler.codec.http.websocketx.WebSocketVersion;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;

/**
 * 基于websocket的netty客户端
 *
 */
public class ClientByNetty {


    public static void main(String[] args) throws Exception {
        //netty基本操作，线程组
        EventLoopGroup group = new NioEventLoopGroup();
        //netty基本操作，启动类
        Bootstrap boot = new Bootstrap();
        boot.option(ChannelOption.SO_KEEPALIVE, true)
                .option(ChannelOption.TCP_NODELAY, true)
                .group(group)
                .handler(new LoggingHandler(LogLevel.INFO))
                .channel(NioSocketChannel.class)
                .handler(new ChannelInitializer<SocketChannel>() {
                    protected void initChannel(SocketChannel socketChannel) throws Exception {
                        ChannelPipeline pipeline = socketChannel.pipeline();
                        pipeline.addLast("http-codec",new HttpClientCodec());
                        pipeline.addLast("aggregator",new HttpObjectAggregator(1024*1024*10));
                        pipeline.addLast("hookedHandler", new ClientByNettyHandler());
                    }
                });
        //websocke连接的地址，/jtzfzd是因为在服务端的websockethandler设置的  http://xmzwyy.qicp.vip
        URI websocketURI = new URI("ws://localhost:8082/jtzfzd");
//        URI websocketURI = new URI("ws://xmzwyy.qicp.vip/jtzfzd");ws://192.125.62.189:8082/jtzfzd

        HttpHeaders httpHeaders = new DefaultHttpHeaders();
        //进行握手
        WebSocketClientHandshaker handshaker = WebSocketClientHandshakerFactory.newHandshaker(websocketURI, WebSocketVersion.V13, (String) null, true, httpHeaders);
        //客户端与服务端连接的通道，final修饰表示只会有一个
        final Channel channel = boot.connect(websocketURI.getHost(), 8082).sync().channel();
//        final Channel channel = boot.connect(websocketURI.getHost(), websocketURI.getPort()).sync().channel();
        ClientByNettyHandler handler = (ClientByNettyHandler) channel.pipeline().get("hookedHandler");
        handler.setHandshaker(handshaker);
        handshaker.handshake(channel);
        //阻塞等待是否握手成功
        handler.handshakeFuture().sync();
        System.out.println("握手成功");
        //给服务端发送的内容，如果客户端与服务端连接成功后，可以多次掉用这个方法发送消息
//        String json = "{\"InterfaceType\":\"OnlineCarHailingGPS\",\"dataList\":[{\"uuid\":\"6dd4ab4c167a475cba6fa07cb856105c\",\"driverName\":\"郑睿明\",\"driverIdCode\":\"110101199003071778\",\"vehicleLicense\":\"京A47280\",\"gpsTime\":\"2020-08-07 02:24:00\",\"lon\":\"116.30153300000000626823748461902141571044921875\",\"lat\":\"40.054022000000003345121513120830059051513671875\",\"speed\":\"0\",\"operateType\":\"EMPTY\",\"positionType\":\"AUTO\",\"azimuth\":\"0\",\"warnStatus\":\"0\",\"alarmStatus\":\"\",\"adminCode\":\"110108\",\"orderNo\":\"\",\"altitude\":\"0\",\"vehStatus\":\"\",\"enCode\":\"2\"}]}";
        String json = "{\"InterfaceType\":\"SingleOperation\",\"dataList\":[{\"passengerTime\":\"50\",\"callCharge\":\"1\",\"posPay\":\"0\",\"specialTimesNote\":\"\",\"driverIdCode\":\"23088219960718147X\",\"passengerTel\":\"18846194299\",\"nightAddCharge\":\"\",\"waitingTime\":\"12\",\"lowSpeedTime\":\"80\",\"extraCharge\":\"1\",\"bargain\":\"1\",\"specialTimes\":\"\",\"uuid\":\"001\",\"realOnLocation\":\"北京市海淀区中关村国际创新大厦\",\"elePay\":\"133\",\"otherExtraCharge\":\"\",\"waitMil\":\"14\",\"calTime\":\"\",\"onTime\":\"2022-02-02 12:12:12\",\"orderTime\":\"2022-02-02\",\"realOffLocation\":\"北京市大兴区清源西里\",\"billStatus\":\"0\",\"realVehicleLon\":\"null\",\"cash\":\"600\",\"waitingCharge\":\"4\",\"destVehLon\":\"54.323223\",\"vehicleLicense\":\"京B2332\",\"operateFlag\":\"1\",\"rushAddCharge\":\"1\",\"destVehLat\":\"5.232322\",\"driverIncome\":\"122\",\"orderNo\":\"001\",\"driverReceivable\":\"122\",\"receivable\":\"133\",\"ePay\":\"\",\"noneMil\":\"50\",\"receiveTime\":\"2022-04-13 10:57:00\",\"passengerMil\":\"null\",\"transPriceType\":\"\",\"realVehicleLat\":\"4.23232323\",\"dynamicsAddCharge\":\"32\",\"paid\":\"133\",\"driverName\":\"xmz\",\"offTime\":\"2022-02-02 15:15:15\",\"calStatus\":\"1\",\"posAgency\":\"\",\"dataSource\":\"\"}]}";


        for (int i = 0; i <1 ; i++) {
            sengMessage(channel,json);
        }
    }

    public static void sengMessage(Channel channel,String putMessage){
        //发送的内容，是一个文本格式的内容
//        String putMessage="你好，我是客户端";
        TextWebSocketFrame frame = new TextWebSocketFrame(putMessage);
        channel.writeAndFlush(frame).addListener(new ChannelFutureListener() {
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                if (channelFuture.isSuccess()) {
                    System.out.println("消息发送成功，发送的消息是："+putMessage);
                } else {
                    System.out.println("消息发送失败 " + channelFuture.cause().getMessage());
                }
            }
        });
    }

}
