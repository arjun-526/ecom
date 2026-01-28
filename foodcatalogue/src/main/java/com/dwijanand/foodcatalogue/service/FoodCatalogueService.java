package com.dwijanand.foodcatalogue.service;

import com.dwijanand.foodcatalogue.config.CommonConfig;
import com.dwijanand.foodcatalogue.dto.FoodCataloguePage;
import com.dwijanand.foodcatalogue.dto.FoodItemDTO;
import com.dwijanand.foodcatalogue.dto.Restaurant;
import com.dwijanand.foodcatalogue.entity.FoodItem;
import com.dwijanand.foodcatalogue.mapper.FoodItemMapper;
import com.dwijanand.foodcatalogue.repo.FoodItemRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodCatalogueService {

    private final FoodItemRepo foodItemRepo;
    private final RestClient.Builder restClientBuilder;
    private final CommonConfig commonConfig;

    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {
       FoodItem foodItem =foodItemRepo.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO));
       return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(foodItem);
    }

    public List<FoodItemDTO> addBulkFoodItems(List<FoodItemDTO> foodItemDTOList) {
        List<FoodItem> foodItems = foodItemDTOList.stream()
                .map(FoodItemMapper.INSTANCE::mapFoodItemDTOToFoodItem)
                .toList();
        List<FoodItem> savedFoodItems = foodItemRepo.saveAll(foodItems);
        return savedFoodItems.stream()
                .map(FoodItemMapper.INSTANCE::mapFoodItemToFoodItemDTO)
                .toList();
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId) {

        //food item list
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        // restaurant details
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);

        return createFoodCataloguePage(restaurant, foodItemList);
    }

    private FoodCataloguePage createFoodCataloguePage(Restaurant restaurant, List<FoodItem> foodItemList) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId) {
        RestClient restClient = restClientBuilder.build();

        // This URL can now resolve through Eureka because of @LoadBalanced
        String url = commonConfig.getRestaurantServiceBaseUrl() + restaurantId;
      return  restClient.get().uri(url)
                .retrieve()
                .body(Restaurant.class);

    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
        return foodItemRepo.findByRestaurantId(restaurantId);
    }
}
