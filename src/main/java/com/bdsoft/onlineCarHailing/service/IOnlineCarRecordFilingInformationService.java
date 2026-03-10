package com.bdsoft.onlineCarHailing.service;

import com.bdsoft.onlineCarHailing.entity.OnlineCarRecordFilingInformation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.onlineCarHailing.model.OnlineCarRecordFilingInformationModel;
import com.bdsoft.util.ResultData;

import java.io.IOException;

/**
 * <p>
 * 网约车人车备案信息表 服务类
 * </p>
 *
 * @author 徐明志
 * @since 2026-01-12
 */
public interface IOnlineCarRecordFilingInformationService extends IService<OnlineCarRecordFilingInformation> {

    ResultData receive(OnlineCarRecordFilingInformationModel carRecordFilingnModel) throws IOException;
}
