package top.zjl.vo;

import lombok.Data;

/**
 * @Description: 支付参数
 * @Author: zjl
 * @Date: 2022/1/18
 */
@Data
public class PayVO {
    // 商户订单号
    private String outTradeNo;
    // 商品名称
    private String subject;
    // 商品描述
    private String totalAmount;
}
