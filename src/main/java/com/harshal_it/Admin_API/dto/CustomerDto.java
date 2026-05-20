package com.harshal_it.Admin_API.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Data
public class CustomerDto {
    private Long customerId;
    private String email;
    private String password;
    private String passwordUpdated;
    private String phoneNo;
    private LocalDate createdOn;
    private LocalDate modifiedOn;
}
