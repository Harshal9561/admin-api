package com.harshal_it.Admin_API.dto;

import com.harshal_it.Admin_API.entity.Customer;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class ShippingDto {
    private Long id;
    private String houseNo;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String addressType;
    private String deleteSw;
    private Customer customer;
}
