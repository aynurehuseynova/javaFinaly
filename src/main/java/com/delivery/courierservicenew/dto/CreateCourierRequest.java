package com.delivery.courierservicenew.dto;

import com.delivery.courierservicenew.enums.CourierStatus;
import lombok.Data;

@Data
public class CreateCourierRequest {

    private String fullName;
    private CourierStatus status;

}