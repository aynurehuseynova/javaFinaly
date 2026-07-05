package com.delivery.courierservicenew.service;
import com.delivery.courierservicenew.dto.CreateCourierRequest;
import com.delivery.courierservicenew.dto.CourierResponse;
import com.delivery.courierservicenew.entity.CourierEntity;
import com.delivery.courierservicenew.enums.CourierStatus;
import com.delivery.courierservicenew.mapper.CourierMapper;
import com.delivery.courierservicenew.repository.CourierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourierService {

    private final CourierRepository courierRepository;


   public void createCourier(CreateCourierRequest createCourierRequest){
       courierRepository.save(CourierMapper.mapToCourierEntity(createCourierRequest));
   }

    public CourierResponse getAvailableCourier() {
        return courierRepository.findAll()
                .stream()
                .filter(c -> c.getStatus().equals(CourierStatus.FREE))
                .findFirst()
                .map(CourierMapper::mapToCourierDto)
                .orElseThrow(() -> new RuntimeException("Free courier not found"));
    }
    public CourierResponse getCourierById(Long id) {

        CourierEntity courier = courierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Courier not found"));

        return mapToResponse(courier);
    }
    private CourierResponse mapToResponse(CourierEntity courier) {

        return CourierMapper.mapToCourierDto(courier);
    }
    public CourierResponse updateCourier(Long id, CreateCourierRequest request) {

        CourierEntity courier = courierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Courier not found"));

        courier.setFullName(request.getFullName());

        CourierEntity updatedCourier = courierRepository.save(courier);

        return mapToResponse(updatedCourier);
    }
    public void assignCourier(Long id)
    {
        CourierEntity courier = courierRepository.findById(id) .orElseThrow(() -> new RuntimeException("Courier not found"));
       courier.setStatus(CourierStatus.BUSY);
       courierRepository.save(courier); }
    public void deleteCourier(Long id) {

        CourierEntity courier = courierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Courier not found"));

        courierRepository.delete(courier);
    }
}