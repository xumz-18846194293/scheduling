package com.bdsoft.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 订单日志表
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SYS_LOG")
public class SysLog implements Serializable {

    private static final long serialVersionUID = 1L;

    public SysLog(){

    }
    public SysLog(String content, Integer dataCount, Date createTime, String interfaceName, String interfaceNameUrl){
        this.content = content;
        this.dataCount = dataCount;
        this.createTime = createTime;
        this.interfaceName = interfaceName;
        this.interfaceNameUrl = interfaceNameUrl;
    }

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 内容
     */
    @TableField("CONTENT")
    private String content;

    /**
     * 数据条数
     */
    @TableField("DATA_COUNT")
    private Integer dataCount;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 接口名称
     */
    @TableField("INTERFACE_NAME")
    private String interfaceName;

    /**
     * 接口url
     */
    @TableField("INTERFACE_NAME_URL")
    private String interfaceNameUrl;

    /**
     *调用开始时间
     */
    @TableField("START_TIME")
    private Date startTime;

    /**
     * 调用结束时间
     */
    @TableField("END_TIME")
    private Date endTime;

    /**
     * 接口参数
     */
    @TableField("PARAMS")
    private String params;

    /**
     * 数据处理类型
     */
    @TableField("TYPE")
    private String type;

    /**
     *状态码(200:成功,500:失败)
     */
    @TableField("CODE")
    private Integer code;


}
