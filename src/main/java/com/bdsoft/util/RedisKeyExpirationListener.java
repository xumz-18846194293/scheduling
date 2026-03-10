package com.bdsoft.util;



import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.ISysCountService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.KeyExpirationEventMessageListener;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/**
 * redis过期时间监听逻辑类.
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName RedisKeyExpirationListener.java
 * @createTime 2022年06月30日 10:40:00
 */
@Component
public class RedisKeyExpirationListener extends KeyExpirationEventMessageListener {
    @Autowired      //手动配置了RedisConfig之后，在spring上下文就存在了RedisTemplate<String,Object>类型的Bean
    private RedisTemplate<String, Object> redisTemplate;

    public RedisKeyExpirationListener(RedisMessageListenerContainer listenerContainer) {
        super(listenerContainer);
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String expiredKey = message.toString();//获取所有key
            if(expiredKey.startsWith(JtwGPSConstant.REDIS_KEY_GPS_PREFIX)){
                GeoOperations geoOperations = redisTemplate.opsForGeo();
                String certId = expiredKey.substring(JtwGPSConstant.REDIS_KEY_GPS_PREFIX.length(), expiredKey.length());
                //手动删除某个过期的GPS数据
                geoOperations.remove(RedisGeoUtil.GEO_KEY,certId);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    /**
     * 设置key-value并设置过期时间(秒)
     * @param key
     * @param value
     * @param timeout
     */
    private void setExpireKeyValue(String key, Object value, long timeout){
        redisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
        System.out.println("vehicleNo: 当前存储键值对为=>key="+key+",value="+value);
    }

    /**
     * 设置不过期键值对
     * @param key
     * @param value
     */
    private void setKeyValue(String key, Object value){
        redisTemplate.opsForValue().set(key, value);
        System.out.println("vehicleNo: 当前存储键值对为=>key="+key+",value="+value);
    }

    /**
     * 返回某个ket的value
     */
    public RedisGeoCommands.GeoLocation getVehicleRedisEntity(String key){
        Object value = redisTemplate.opsForValue().get(key);
        RedisGeoCommands.GeoLocation entity = null;
        if (value != null) {
            Gson gson = new GsonBuilder().create();
            entity = gson.fromJson(JsonParser.parseString(value.toString()).getAsJsonObject(), RedisGeoCommands.GeoLocation.class);
        }
        return entity;
    }

    /**
     * 返回 key 的剩余的过期时间
     */
    private Long getExpire(String key, TimeUnit unit) {
        System.out.println("key:" + key + ", expire: " + redisTemplate.getExpire(key, unit));
        return redisTemplate.getExpire(key, unit);
    }

    /**
     * 删除某个key
     */
    public void deleteRedisKey(String key){
        redisTemplate.delete(key);
    }
}
