package com.bdsoft.sharedinterface.model;

import lombok.Data;

/**
 * @ description: 查询巡游车人员人脸照片实体类
 * @ author xumz
 * @ date 2025/11/13 21:58
 * @ version 1.0
 */
@Data
public class TaxiInformationModel {
    private String idCard;
    private byte[] photo;
}
