package com.kishor.restaurent_listing.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RestaurantDTO {

     private Long id;
    private String name;
    private String address;
    private String city;
    private String description;

}
