package com.bdsoft.overrunTransport.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.sql.Blob;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 超限运输文件表
 * @author 刘雨晨
 * @since 2022-04-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("OVERRUN_TRANSPORT_FILES")
public class OverrunTransportFiles implements Serializable {

    private static final long serialVersionUID = 1L;

    /*
     * uuid
     * */
    @TableId("ID")
    private String id;

    /*
     * 外键id
     * */
    @TableField("T_ID")
    private String tId;

    /*
     * 文件类型，后缀
     * */
    @TableField("FILE_TYPE")
    private String fileType;

    /*
     * 文件名称
     * */
    @TableField("FILE_NAME")
    private String fileName;

    /*
     * 文件字节
     * */
    @TableField("FILE_BYTES")
    private byte[] fileBytes;

    /*
    * 类型：0 通行证 1护送方案
    * */
    @TableField("TYPE")
    private String type;

    /*
     * 创建时间
     * */
    @TableField("CREATEDATE")
    private Date createDate;


}
