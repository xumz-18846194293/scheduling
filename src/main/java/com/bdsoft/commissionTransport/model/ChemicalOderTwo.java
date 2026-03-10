package com.bdsoft.commissionTransport.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
public class ChemicalOderTwo implements Serializable {
    private String ID;

    @Alias("OOO")
    private String goodsInfoJson;
}
