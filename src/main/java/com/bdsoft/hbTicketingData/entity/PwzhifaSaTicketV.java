package com.bdsoft.hbTicketingData.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PWZHIFA_SA_TICKET_V")
public class PwzhifaSaTicketV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long ticketId;

    private Long orderId;

    private Long orderType;

    private Long planId;

    private Long schId;

    private Long schType;

    private Long ticketNo;

    private Long paperNo;

    private Long takeNo;

    private Long takePassword;

    private Long seatType;

    private Long seatNo;

    private Long ticketType;

    private Long childFlag;

    private String name;

    private String mobile;

    private Long idType;

    private String idCard;

    private Long beginStop;

    private Long endStop;

    private Date beginDate;

    private Date beginTime;

    private Long ticketStatus;

    private Long checkStatus;

    private String checkTime;

    private Long checkPlanId;

    private Long rebookNo;

    private Long insureNum;

    private String insureNo;

    private BigDecimal ticketAmount;

    private BigDecimal insureAmount;

    private BigDecimal payAmount;

    private String payTime;

    private String payNo;

    private String printTime;

    private Long refundType;

    private String refundTime;

    private String refundNo;

    private Long refundPaperNo;

    private Long refundRate;

    private BigDecimal refundAmount;

    private String refundUser;

    private BigDecimal realAmount;

    private Long sUser;

    private Long sStation;

    private Long channelCode;

    private String sAtime;

    private String sMtime;

    private Long accountId;

    private String passId;

    private Long oldSchId;

    private BigDecimal upperLimitPrice;

    private Long refundStatus;

    private Long invalidPaperNo;

    private Long payType;

    private Long cancelType;

    private Long routeId;

    private Long departureStop;

    private BigDecimal rateAmount;

    private String refundPrintUser;

    private String refundPrintTime;

    private Long printUser;

    private String refundInsureNo;

    private BigDecimal secondRefundAmount;

    private Long insureCode;

    private Long insureStatus;

    private BigDecimal actualAmount;

    private String refundInsureTime;

    private Long refundInsureUser;

    private String idCardDec;

    private String mobileDec;

    private String idCardEnc;

    private String mobileEnc;

    private String payInsureTime;

    private Long payInsureUser;

    private String elTicketNo;

    private String wxUnionId;


}
