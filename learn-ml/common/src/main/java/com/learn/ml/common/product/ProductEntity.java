package com.learn.ml.common.product;

import lombok.Data;
import java.io.Serializable;

@Data
public class ProductEntity  implements Serializable  {
     private static final long serialVersionUID = 1L;

    /**
     * 订单ID (主键)
     */
    private String id;

    /**
     * 订单总额
     */
    private String totalAmount;

    /**
     * 下单用户id
     */
    private String userId;

    /**
     * 用户昵称
     */
    private String nickName;

    /**
     * 派送地址
     */
    private String address;

    /**
     * 商品列表 (建议用JSON字符串或业务拆分)
     */
    private String productList;
}
