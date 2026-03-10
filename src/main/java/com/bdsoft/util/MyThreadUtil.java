package com.bdsoft.util;

import cn.hutool.core.thread.ThreadUtil;

import java.util.concurrent.ExecutorService;

/**
 * @version V1.0
 * @Title: MyThreadUtil
 * @Package com.bdsoft.util
 * @Description: 自己创建线程池 利用hutool工具
 * @author: 徐明志
 * @date: 2022/3/10 20:59
 * @Copyright:
 */
public class MyThreadUtil {
    //初始线程池大小
    int corePoolSize = Integer.valueOf( CommonUtils.getCommonConfig("thread.corePoolSize"));
    //最大线程池大小
    int maximumPoolSize = Integer.valueOf( CommonUtils.getCommonConfig("thread.maximumPoolSize"));
    //最大任务队列大小
    int maximumQueueSize = Integer.valueOf( CommonUtils.getCommonConfig("thread.maximumQueueSize"));

    public static   ExecutorService MyexecutorService = null;
    public MyThreadUtil(){
        if(MyexecutorService == null){
            MyexecutorService =  ThreadUtil.newExecutor(corePoolSize,maximumPoolSize,maximumQueueSize);
        }
    }

}
