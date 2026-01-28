package com.dwijanand.foodcatalogue.controller;


import com.dwijanand.foodcatalogue.dto.FoodCataloguePage;
import com.dwijanand.foodcatalogue.dto.FoodItemDTO;
import com.dwijanand.foodcatalogue.service.FoodCatalogueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foodCatalogue")
@RequiredArgsConstructor
@CrossOrigin
public class FoodCatalogueController {

    private final FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO) {
        FoodItemDTO addedFoodItem = foodCatalogueService.addFoodItem(foodItemDTO);
        return new ResponseEntity<>(addedFoodItem, HttpStatus.CREATED);
    }

    @GetMapping("/fetchRestaurantAndFoodItemsById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> getFoodItems(@PathVariable Integer restaurantId) {
       FoodCataloguePage foodCataloguePage= foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
       return  new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);
    }

    @PostMapping("/addBulkFoodItems")
    public ResponseEntity<List<FoodItemDTO>> addBulkFoodItems(@RequestBody List<FoodItemDTO> foodItemDTOList) {
        List<FoodItemDTO> addedFoodItems = foodCatalogueService.addBulkFoodItems(foodItemDTOList);
        return new ResponseEntity<>(addedFoodItems, HttpStatus.CREATED);
    }
}
