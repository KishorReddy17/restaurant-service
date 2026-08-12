package com.kishor.restaurent_listing.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kishor.restaurent_listing.dto.RestaurantDTO;
import com.kishor.restaurent_listing.entity.Restuarant;
import com.kishor.restaurent_listing.mapper.RestaurantMapper;
import com.kishor.restaurent_listing.repo.RestaurantRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepo restaurantRepo;

    public List<RestaurantDTO> findAll() {
        List<Restuarant>  result = restaurantRepo.findAll();

       List<RestaurantDTO> dtoList= result.stream().map(each-> RestaurantMapper.INSTANCE.mapRestarantToRestaurantDTO(each)).toList();

        return dtoList;
    }

    public RestaurantDTO save(RestaurantDTO restaurantDTO){

        Restuarant saveRestuarant = restaurantRepo.save(RestaurantMapper.INSTANCE.mapRestaurantDTOToRestuarant(restaurantDTO));

        return RestaurantMapper.INSTANCE.mapRestarantToRestaurantDTO(saveRestuarant);
    }

}
