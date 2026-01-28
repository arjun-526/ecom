package com.dwijanand.restaurantlisting.service.impl;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import com.dwijanand.restaurantlisting.entity.Restaurant;
import com.dwijanand.restaurantlisting.mapper.RestaurantMapper;
import com.dwijanand.restaurantlisting.repository.RestaurantRepository;
import com.dwijanand.restaurantlisting.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;


    @Override
    public List<RestaurantDTO> findAllRestaurants() {
        List<Restaurant> restaurants = restaurantRepository.findAll();
        //map it to List of DTOs
        return restaurants.stream().map(RestaurantMapper.INSTANCE::restaurantToRestaurantDTO).toList();
    }

    @Override
    public RestaurantDTO addRestaurant(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = RestaurantMapper.INSTANCE.restaurantDTOToRestaurant(restaurantDTO);
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return RestaurantMapper.INSTANCE.restaurantToRestaurantDTO(savedRestaurant);
    }

    @Override
    public ResponseEntity<RestaurantDTO> fetchRestaurantById(int id) {
       Optional<Restaurant> restaurant = restaurantRepository.findById(id);
         if(restaurant.isPresent()){
              RestaurantDTO restaurantDTO = RestaurantMapper.INSTANCE.restaurantToRestaurantDTO(restaurant.get());
              return new ResponseEntity<>(restaurantDTO, HttpStatus.OK);
            }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @Override
    public List<RestaurantDTO> addRestaurants(List<RestaurantDTO> restaurantDTOs) {
        List<Restaurant> restaurants = restaurantDTOs.stream()
                .map(RestaurantMapper.INSTANCE::restaurantDTOToRestaurant)
                .toList();

        List<Restaurant> savedRestaurants = restaurantRepository.saveAll(restaurants);

        return savedRestaurants.stream()
                .map(RestaurantMapper.INSTANCE::restaurantToRestaurantDTO)
                .toList();
    }

}
