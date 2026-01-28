package com.dwijanand.foodcatalogue.service;

import com.dwijanand.foodcatalogue.config.CommonConfig;
import com.dwijanand.foodcatalogue.dto.FoodCataloguePage;
import com.dwijanand.foodcatalogue.dto.FoodItemDTO;
import com.dwijanand.foodcatalogue.dto.Restaurant;
import com.dwijanand.foodcatalogue.entity.FoodItem;
import com.dwijanand.foodcatalogue.repo.FoodItemRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FoodCatalogueServiceTest {

    @Mock
    private FoodItemRepo foodItemRepo;

    @Mock
    private RestClient.Builder restClientBuilder;

    @Mock
    private CommonConfig commonConfig;

    @InjectMocks
    private FoodCatalogueService foodCatalogueService;

    @Test
    void addFoodItem_shouldSaveAndReturnMappedDto() {
        // Arrange
        FoodItemDTO dto = new FoodItemDTO(0, "Pizza", "Cheesy", true, 9.99, 1, 5);
        FoodItem saved = new FoodItem(42, "Pizza", "Cheesy", true, 9.99, 1, 5);

        when(foodItemRepo.save(any(FoodItem.class))).thenReturn(saved);

        // Act
        FoodItemDTO result = foodCatalogueService.addFoodItem(dto);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(saved.getId());
        assertThat(result.getItemName()).isEqualTo(saved.getItemName());
        assertThat(result.getItemDescription()).isEqualTo(saved.getItemDescription());
        assertThat(result.isVeg()).isEqualTo(saved.isVeg());
        assertThat(result.getPrice()).isEqualTo(saved.getPrice());
        assertThat(result.getRestaurantId()).isEqualTo(saved.getRestaurantId());
        assertThat(result.getQuantity()).isEqualTo(saved.getQuantity());

        verify(foodItemRepo).save(any(FoodItem.class));
    }

    @Test
    void fetchFoodCataloguePageDetails_shouldReturnPageWithItemsAndRestaurant() {
        // Arrange
        Integer restaurantId = 7;

        FoodItem item = new FoodItem(1, "Burger", "Tasty", false, 5.5, restaurantId, 10);
        List<FoodItem> items = List.of(item);
        when(foodItemRepo.findByRestaurantId(restaurantId)).thenReturn(items);

        // Prepare RestClient and fluent chain mocks
        RestClient restClient = mock(RestClient.class);
        // The RestClient fluent interfaces (RequestBodyUriSpec / ResponseSpec) are nested types
        RestClient.RequestBodyUriSpec requestSpec = mock(RestClient.RequestBodyUriSpec.class);
        RestClient.ResponseSpec responseSpec = mock(RestClient.ResponseSpec.class);

        when(restClientBuilder.build()).thenReturn(restClient);
        doReturn(requestSpec).when(restClient).get();

        String base = "http://restaurant-service/";
        when(commonConfig.getRestaurantServiceBaseUrl()).thenReturn(base);

        Restaurant restaurant = new Restaurant(restaurantId, "Resto", "Addr", "City", "Desc");

        when(requestSpec.uri(anyString())).thenReturn(requestSpec);
        when(requestSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.body(Restaurant.class)).thenReturn(restaurant);

        // Act
        FoodCataloguePage page = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);

        // Assert
        assertThat(page).isNotNull();
        assertThat(page.getRestaurant()).isEqualTo(restaurant);
        assertThat(page.getFoodItemList()).isEqualTo(items);

        // capture url passed to uri()
        ArgumentCaptor<String> urlCaptor = ArgumentCaptor.forClass(String.class);
        verify(requestSpec).uri(urlCaptor.capture());
        String passedUrl = urlCaptor.getValue();
        assertThat(passedUrl).isEqualTo(base + restaurantId);

        verify(foodItemRepo).findByRestaurantId(restaurantId);
        verify(restClientBuilder).build();
        verify(restClient).get();
        verify(requestSpec).retrieve();
        verify(responseSpec).body(Restaurant.class);
    }

    @Test
    void fetchFoodCataloguePageDetails_shouldHandleEmptyFoodItems() {
        // Arrange
        Integer restaurantId = 99;
        when(foodItemRepo.findByRestaurantId(restaurantId)).thenReturn(Collections.emptyList());

        RestClient restClient = mock(RestClient.class);
        RestClient.RequestBodyUriSpec requestSpec = mock(RestClient.RequestBodyUriSpec.class);
        RestClient.ResponseSpec responseSpec = mock(RestClient.ResponseSpec.class);

        when(restClientBuilder.build()).thenReturn(restClient);
        doReturn(requestSpec).when(restClient).get();
        when(commonConfig.getRestaurantServiceBaseUrl()).thenReturn("http://x/");

        Restaurant restaurant = new Restaurant(restaurantId, "Name", "A", "C", "D");
        when(requestSpec.uri(anyString())).thenReturn(requestSpec);
        when(requestSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.body(Restaurant.class)).thenReturn(restaurant);

        // Act
        FoodCataloguePage page = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);

        // Assert
        assertThat(page).isNotNull();
        assertThat(page.getRestaurant()).isEqualTo(restaurant);
        assertThat(page.getFoodItemList()).isEmpty();

        verify(foodItemRepo).findByRestaurantId(restaurantId);
    }
}
