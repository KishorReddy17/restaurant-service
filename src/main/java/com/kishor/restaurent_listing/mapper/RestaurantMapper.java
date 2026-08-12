package com.kishor.restaurent_listing.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.kishor.restaurent_listing.dto.RestaurantDTO;
import com.kishor.restaurent_listing.entity.Restuarant;

@Mapper
public interface RestaurantMapper {

    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    Restuarant mapRestaurantDTOToRestuarant(RestaurantDTO restaurantDTO);
    RestaurantDTO mapRestarantToRestaurantDTO(Restuarant restuarant);


}
