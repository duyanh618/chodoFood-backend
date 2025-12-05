package com.chodofood.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequest {
    private List<OrderItemRequest> items;
    private BigDecimal subtotal;
    private BigDecimal deliveryFee;
    private BigDecimal discount;
    private BigDecimal total;
    private String paymentMethod;
    private DeliveryInfo deliveryInfo;
    
    @Data
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
    }
    
    @Data
    public static class DeliveryInfo {
        private String name;
        private String phone;
        private String address;
    }
}