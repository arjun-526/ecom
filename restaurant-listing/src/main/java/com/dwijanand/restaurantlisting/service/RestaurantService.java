package com.dwijanand.restaurantlisting.service;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface RestaurantService {
    List<RestaurantDTO> findAllRestaurants();

    RestaurantDTO addRestaurant(RestaurantDTO restaurantDTO);

    ResponseEntity<RestaurantDTO> fetchRestaurantById(int id);

    List<RestaurantDTO> addRestaurants(List<RestaurantDTO> restaurantDTOs);
}
