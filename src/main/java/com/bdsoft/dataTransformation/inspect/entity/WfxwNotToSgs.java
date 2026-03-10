package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 不需要共享经信局的违法行为
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-02-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("WFXW_NOT_TO_SGS")
public class WfxwNotToSgs implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("HYLB")
    private String hylb;

    @TableField("WFXW")
    private String wfxw;

    @TableField("WFQX")
    private String wfqx;


}
