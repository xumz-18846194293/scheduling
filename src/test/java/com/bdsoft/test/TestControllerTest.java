package com.bdsoft.test;

import com.bdsoft.util.RedisGeoUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.concurrent.TimeUnit;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName TestControllerTest.java
 * @createTime 2022年06月30日 10:55:00
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {com.bdsoft.SchedulingApplication.class}, properties = {"application.yml"})
public class TestControllerTest {

    @Autowired
    RedisGeoUtil redisGeoUtil;

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    public void test() throws InterruptedException {
        System.out.println("8888888888888888888888888888888888");
        redisTemplate.opsForValue().set("JTW_GEO_1", "哇哈哈", 10, TimeUnit.SECONDS);
        Thread.sleep(1000);
        redisTemplate.opsForValue().set("JTW_GEO_1", "哇哈哈", 10, TimeUnit.SECONDS);
    }

    class Thread1 implements Runnable{
        @Override
        public void run() {

        }
    }
}
