package com.bdsoft.hbTicketingData.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 字典名称,字典主键
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class PwzhifaSyServDictItemV implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 字典名称,字典主键
     */
    @TableField("DICT_ID")
    private String dictId;

    /**
     * 字典项编码,字典项编码
     */
    @TableField("ITEM_CODE")
    private String itemCode;

    /**
     * 字典项名称,字典项名称
     */
    @TableField("ITEM_NAME")
    private String itemName;


}
