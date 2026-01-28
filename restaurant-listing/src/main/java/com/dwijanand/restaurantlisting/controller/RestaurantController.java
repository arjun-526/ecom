package com.dwijanand.restaurantlisting.controller;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import com.dwijanand.restaurantlisting.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.dwijanand.restaurantlisting.constants.RestaurantConstants.ENDPOINT;

@RestController
@RequestMapping(ENDPOINT)
@RequiredArgsConstructor
@CrossOrigin
public class RestaurantController {

    private final RestaurantService restaurantService;

    @GetMapping("/fetchAllRestaurants")
    public ResponseEntity<List<RestaurantDTO>> getAllRestaurants() {
        List<RestaurantDTO> allRestaurant = restaurantService.findAllRestaurants();
        return new ResponseEntity<>(allRestaurant, HttpStatus.OK);
    }

    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantDTO> saveRestaurant(@RequestBody RestaurantDTO restaurantDTO) {

        RestaurantDTO restaurantAdded = restaurantService.addRestaurant(restaurantDTO);
        return new ResponseEntity<>(restaurantAdded, HttpStatus.CREATED);
    }

    @PostMapping("/addRestaurants")
    public ResponseEntity<List<RestaurantDTO>> saveRestaurants(@RequestBody List<RestaurantDTO> restaurantDTOs) {
        List<RestaurantDTO> restaurantsAdded = restaurantService.addRestaurants(restaurantDTOs);
        return new ResponseEntity<>(restaurantsAdded, HttpStatus.CREATED);
    }


    @GetMapping("/fetchById/{id}")
    public ResponseEntity<RestaurantDTO> getRestaurantById(@PathVariable int id) {
        return restaurantService.fetchRestaurantById(id);

    }
}
