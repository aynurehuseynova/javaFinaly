package com.delivery.courierservicenew.mapper;

import com.delivery.courierservicenew.dto.CourierResponse;
import com.delivery.courierservicenew.dto.CreateCourierRequest;
import com.delivery.courierservicenew.entity.CourierEntity;

public class CourierMapper {

    public static CourierEntity mapToCourierEntity(CreateCourierRequest request)
    {
        CourierEntity courierEntity = new CourierEntity();
        courierEntity.setStatus(request.getStatus());
        courierEntity.setFullName(request.getFullName());
        return courierEntity;
    }

    public static CourierResponse mapToCourierDto(CourierEntity courierEntity)
    {
        CourierResponse courierResponse = new CourierResponse();
        courierResponse.setId(courierEntity.getId());
        courierResponse.setFullName(courierEntity.getFullName());
        courierResponse.setStatus(courierEntity.getStatus());
        return courierResponse;
    }
}
