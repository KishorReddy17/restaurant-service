package com.kishor.restaurent_listing.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import com.kishor.restaurent_listing.dto.RestaurantDTO;
import com.kishor.restaurent_listing.service.RestaurantService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/retaurant")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping("all")
    public ResponseEntity<List<RestaurantDTO>> fetchAll() {

        List<RestaurantDTO> restaurants = restaurantService.findAll();
        return ResponseEntity.ok(restaurants);
    }

    @PostMapping("save")
    public ResponseEntity<RestaurantDTO> save(RestaurantDTO restaurantDTO) {

        RestaurantDTO saved = restaurantService.save(restaurantDTO);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
        
    }

}
