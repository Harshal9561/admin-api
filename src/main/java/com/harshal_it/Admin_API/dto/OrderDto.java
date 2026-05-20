package com.harshal_it.Admin_API.dto;

import com.harshal_it.Admin_API.entity.Customer;
import com.harshal_it.Admin_API.entity.Shipping;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Data
public class OrderDto {
    private Long orderId;
    private String orderTrackingNo;
    private Double price;
    private Integer totalQuantity;
    private String orderStatus;
    private LocalDate deliveryDate;
    private String paymentStatus;
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String paymentId;
    private String customerEmail;
    private LocalDate createdOn;
    private LocalDate modifiedOn;
    private Customer customer;
    private Shipping shippingEntity;
}
