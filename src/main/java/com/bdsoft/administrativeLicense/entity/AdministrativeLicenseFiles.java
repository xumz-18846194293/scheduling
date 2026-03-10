package com.bdsoft.administrativeLicense.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.sql.Blob;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 路政许可审批数据附件表
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ADMINISTRATIVE_LICENSE_FILES")
public class AdministrativeLicenseFiles implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("FILE_ID")
    private String fileId;

    /**
     * 许可证编号(关联申请书表主键)
     */
    @TableField("SQBH")
    private String sqbh;

    /**
     * 文件流
     */
    @TableField("FILE_BYTES")
    private byte[] fileBytes;

    /**
     * 文件格式
     */
    @TableField("FILE_TYPE")
    private String fileType;

    /**
     * 创建时间
     */
    @TableField("CREATEDATE")
    private Date createDate;

    /**
     * 1决定书、正式附件 2 勘查材料 3 施工方案
     */
    @TableField("TYPE")
    private String type;

    /**
     * 1决定书、正式附件 2 勘查材料 3 施工方案
     */
    @TableField("FILE_NAME")
    private String fileName;


}
