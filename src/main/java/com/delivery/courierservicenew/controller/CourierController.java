package com.delivery.courierservicenew.controller;

import com.delivery.courierservicenew.dto.CreateCourierRequest;
import com.delivery.courierservicenew.dto.CourierResponse;
import com.delivery.courierservicenew.service.CourierService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/couriers")
@RequiredArgsConstructor
public class CourierController {

    private final CourierService courierService;


    @PostMapping
    public void createCourier(@RequestBody CreateCourierRequest request) {
        courierService.createCourier(request);
    }

    @GetMapping("/available")
    public CourierResponse getAvailableCouriers() {
        return courierService.getAvailableCourier();
    }



    @GetMapping("/{id}")
    public CourierResponse getCourierById(@PathVariable Long id) {
        return courierService.getCourierById(id);
    }
    @PutMapping("/{id}")
    public CourierResponse updateCourier(
            @PathVariable Long id,
            @RequestBody CreateCourierRequest request) {

        return courierService.updateCourier(id, request);
    }
    @DeleteMapping("/{id}")
    public void deleteCourier(@PathVariable Long id) {
        courierService.deleteCourier(id);
    }
    @PutMapping("/{id}/assign")
    public void assignCourier(@PathVariable Long id) {
        courierService.assignCourier(id);
    }
}