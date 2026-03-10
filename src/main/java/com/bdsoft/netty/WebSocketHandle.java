package com.bdsoft.netty;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.onlineCarHailingGPS.service.OnlineCarHailingGPSService;
import com.bdsoft.onlineCarHailingGPS.service.SingleOperationService;
import com.bdsoft.system.controller.SystemController;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PongWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.concurrent.GlobalEventExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.net.InetSocketAddress;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static com.bdsoft.util.MyThreadUtil.MyexecutorService;

/**
 * 自定义的handler类
 */
//@Configuration
public class WebSocketHandle extends SimpleChannelInboundHandler<Object> {

    //客户端组
    public static ChannelGroup channelGroup;

    static {
        channelGroup = new DefaultChannelGroup(GlobalEventExecutor.INSTANCE);
    }
    //存储ip和channel的容器
    private static ConcurrentMap<String, Channel> channelMap = new ConcurrentHashMap<>();

    /**
     * Handler活跃状态，表示连接成功
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        System.out.println("与客户端连接成功");
        channelGroup.add(ctx.channel());
    }

    /**
     * @param ctx
     * @param msg
     * @throws Exception
     */
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
        //文本消息
        if (msg instanceof TextWebSocketFrame) {
            //获取当前channel绑定的IP地址
            InetSocketAddress ipSocket = (InetSocketAddress) ctx.channel().remoteAddress();
            String address = ipSocket.getAddress().getHostAddress();
            TextWebSocketFrame textFrame = (TextWebSocketFrame) msg;
            String msgdata = textFrame.text();
//            System.out.println("netty服务端收到消息: " + msgdata);
            //保存信息
            if (msgdata != null && !"".equals(msgdata)) {
                if(textFrame.text() != null){
                    NettyModel nettyModel = JSONUtil.toBean(textFrame.text(),NettyModel.class);
                    //判断消息是否为空
                    if(nettyModel.getInterfaceType()!=null){
                        //网约车GPS数据“OnlineCarHailingGPS”
                        if("OnlineCarHailingGPS".equals(nettyModel.getInterfaceType())){//网约车GPS数据“OnlineCarHailingGPS”
                            //通过class获取Bean.
                            OnlineCarHailingGPSService carHailingGPSService = (OnlineCarHailingGPSService) ApplicationContextUtil.getBean(OnlineCarHailingGPSService.class);
                            List<OnlineCarHailingGPS> onlineCarHailingGPS = (List<OnlineCarHailingGPS>)nettyModel.getDataList(OnlineCarHailingGPS.class);

                            carHailingGPSService.sendingMQGPS(onlineCarHailingGPS);
                            // 把网约车GPS数据存入redis
                            carHailingGPSService.setWycGPSDataToRedis(onlineCarHailingGPS);

                            try{
                                //通过class获取Bean.
                                carHailingGPSService.saveOnlineCarHailingGPS(onlineCarHailingGPS);
                            }catch (Exception e){
                                e.printStackTrace();
                            }

                        }else if("SingleOperation".equals(nettyModel.getInterfaceType())){ //网约车订单数据
                            //通过class获取Bean.
                            SingleOperationService singleOperationService = (SingleOperationService) ApplicationContextUtil.getBean(SingleOperationService.class);
                            singleOperationService.saveSingleOperation((List<SingleOperation>)nettyModel.getDataList(SingleOperation.class));
                        }
//                        MyexecutorService.execute(new WebSocketMessage(nettyModel));
                    }
                }
            }


            //将IP和channel的关系保存
            if (!channelMap.containsKey(address)) {
                channelMap.put(address, ctx.channel());
            }
        } else
            //二进制消息
            if (msg instanceof BinaryWebSocketFrame) {
//                System.out.println("收到二进制消息：" + ((BinaryWebSocketFrame) msg).content().readableBytes());
                BinaryWebSocketFrame binaryWebSocketFrame = new BinaryWebSocketFrame(Unpooled.buffer().writeBytes("hello".getBytes()));
                //给客户端发送的消息
                ctx.channel().writeAndFlush(binaryWebSocketFrame);
            } else
                //ping消息
                if (msg instanceof PongWebSocketFrame) {
                    System.out.println("客户端ping成功");
                } else
                    //关闭消息
                    if (msg instanceof CloseWebSocketFrame) {
                        System.out.println("客户端关闭，通道关闭");
                        Channel channel = ctx.channel();
                        channel.close();
                    }
    }

    /**
     * 未注册状态
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
        System.out.println("等待连接");
    }

    /**
     * 非活跃状态，没有连接远程主机的时候。
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        System.out.println("客户端关闭");
        channelGroup.remove(ctx.channel());
    }


    /**
     * 异常处理
     *
     * @param ctx
     * @param cause
     * @throws Exception
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        try {
            System.out.println("连接异常：" + cause.toString());
        } catch (Exception e) {
            System.out.println("连接异常：" + cause.toString());
            ctx.close();
        }
    }


    /**
     * 给指定用户发内容
     * 后续可以掉这个方法推送消息给客户端
     */
    public void sendMessage(String address) {
        Channel channel = channelMap.get(address);
        String message = "你好，这是指定消息发送";
        channel.writeAndFlush(new TextWebSocketFrame(message));
    }

    /**
     * 群发消息
     */
    public void sendMessageAll() {
        String meesage = "这是群发信息";
        channelGroup.writeAndFlush(new TextWebSocketFrame(meesage));
    }

}
