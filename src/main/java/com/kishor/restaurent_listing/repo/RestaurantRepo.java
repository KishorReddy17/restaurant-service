package com.kishor.restaurent_listing.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kishor.restaurent_listing.entity.Restuarant;

@Repository
public interface RestaurantRepo extends  JpaRepository<Restuarant, Long> {

}
