package com.delivery.courierservicenew.dto;

import com.delivery.courierservicenew.enums.CourierStatus;
import lombok.Data;

@Data
public class CourierResponse {

    private Long id;
    private String fullName;
    private CourierStatus status;

}