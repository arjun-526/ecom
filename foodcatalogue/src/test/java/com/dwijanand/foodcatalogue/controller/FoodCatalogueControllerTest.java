package com.dwijanand.foodcatalogue.controller;

import com.dwijanand.foodcatalogue.dto.FoodCataloguePage;
import com.dwijanand.foodcatalogue.dto.FoodItemDTO;
import com.dwijanand.foodcatalogue.dto.Restaurant;
import com.dwijanand.foodcatalogue.entity.FoodItem;
import com.dwijanand.foodcatalogue.service.FoodCatalogueService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FoodCatalogueControllerTest {

    @Mock
    private FoodCatalogueService foodCatalogueService;

    @InjectMocks
    private FoodCatalogueController controller;

    @Test
    void addFoodItem_shouldReturnCreatedWithBody() {
        // Given
        FoodItemDTO dto = new FoodItemDTO(0, "Sushi", "Fresh", true, 12.5, 2, 3);
        FoodItemDTO saved = new FoodItemDTO(5, "Sushi", "Fresh", true, 12.5, 2, 3);

        when(foodCatalogueService.addFoodItem(dto)).thenReturn(saved);

        // When
        ResponseEntity<FoodItemDTO> response = controller.addFoodItem(dto);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(saved);
        verify(foodCatalogueService).addFoodItem(dto);
    }

    @Test
    void addFoodItem_shouldHandleNonVegItem() {
        // Given
        FoodItemDTO dto = new FoodItemDTO(0, "Chicken Curry", "Spicy chicken", false, 480, 52, 1);
        FoodItemDTO saved = new FoodItemDTO(10, "Chicken Curry", "Spicy chicken", false, 480, 52, 1);

        when(foodCatalogueService.addFoodItem(dto)).thenReturn(saved);

        // When
        ResponseEntity<FoodItemDTO> response = controller.addFoodItem(dto);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody())
                .isNotNull()
                .isEqualTo(saved)
                .satisfies(body -> assertThat(body.isVeg()).isFalse());
    }

    @Test
    void getFoodItems_shouldReturnOkWithPage() {
        // Given
        Integer restaurantId = 11;
        FoodCataloguePage page = new FoodCataloguePage();
        page.setFoodItemList(Collections.emptyList());
        page.setRestaurant(null);

        when(foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId)).thenReturn(page);

        // When
        ResponseEntity<FoodCataloguePage> response = controller.getFoodItems(restaurantId);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(page);
        verify(foodCatalogueService).fetchFoodCataloguePageDetails(restaurantId);
    }

    @Test
    void getFoodItems_shouldReturnPageWithRestaurantAndFoodItems() {
        // Given
        Integer restaurantId = 52;

        FoodItem foodItem1 = new FoodItem();
        foodItem1.setId(1);
        foodItem1.setItemName("Dal Fry");
        foodItem1.setRestaurantId(52);

        FoodItem foodItem2 = new FoodItem();
        foodItem2.setId(2);
        foodItem2.setItemName("Paneer Butter Masala");
        foodItem2.setRestaurantId(52);

        Restaurant restaurant = new Restaurant(52, "Test Restaurant", "123 Main St", "New York", "Best food in town");

        FoodCataloguePage page = new FoodCataloguePage();
        page.setFoodItemList(Arrays.asList(foodItem1, foodItem2));
        page.setRestaurant(restaurant);

        when(foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId)).thenReturn(page);

        // When
        ResponseEntity<FoodCataloguePage> response = controller.getFoodItems(restaurantId);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getFoodItemList()).hasSize(2);
        assertThat(response.getBody().getRestaurant()).isNotNull();
        assertThat(response.getBody().getRestaurant().getId()).isEqualTo(52);
    }

    @Test
    void addBulkFoodItems_shouldReturnCreatedWithListOfAddedItems() {
        // Given
        FoodItemDTO dto1 = new FoodItemDTO(0, "Dal Fry", "Lentils cooked with mixed spices", true, 350, 52, 1);
        FoodItemDTO dto2 = new FoodItemDTO(0, "Paneer Butter Masala", "Cottage cheese in creamy tomato gravy", true, 420, 52, 1);
        FoodItemDTO dto3 = new FoodItemDTO(0, "Chicken Curry", "Chicken cooked in spicy onion gravy", false, 480, 52, 1);

        List<FoodItemDTO> dtoList = Arrays.asList(dto1, dto2, dto3);

        FoodItemDTO saved1 = new FoodItemDTO(1, "Dal Fry", "Lentils cooked with mixed spices", true, 350, 52, 1);
        FoodItemDTO saved2 = new FoodItemDTO(2, "Paneer Butter Masala", "Cottage cheese in creamy tomato gravy", true, 420, 52, 1);
        FoodItemDTO saved3 = new FoodItemDTO(3, "Chicken Curry", "Chicken cooked in spicy onion gravy", false, 480, 52, 1);

        List<FoodItemDTO> savedList = Arrays.asList(saved1, saved2, saved3);

        when(foodCatalogueService.addBulkFoodItems(dtoList)).thenReturn(savedList);

        // When
        ResponseEntity<List<FoodItemDTO>> response = controller.addBulkFoodItems(dtoList);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).hasSize(3);
        assertThat(response.getBody().get(0).getId()).isEqualTo(1);
        assertThat(response.getBody().get(1).getId()).isEqualTo(2);
        assertThat(response.getBody().get(2).getId()).isEqualTo(3);
        verify(foodCatalogueService).addBulkFoodItems(dtoList);
    }

    @Test
    void addBulkFoodItems_shouldHandleEmptyList() {
        // Given
        List<FoodItemDTO> emptyList = Collections.emptyList();

        when(foodCatalogueService.addBulkFoodItems(emptyList)).thenReturn(emptyList);

        // When
        ResponseEntity<List<FoodItemDTO>> response = controller.addBulkFoodItems(emptyList);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEmpty();
        verify(foodCatalogueService).addBulkFoodItems(emptyList);
    }

    @Test
    void addBulkFoodItems_shouldHandleLargeBulkInsert() {
        // Given - Simulating 35 items
        FoodItemDTO dto1 = new FoodItemDTO(0, "Dal Fry", "Lentils cooked with mixed spices", true, 350, 52, 1);
        FoodItemDTO dto2 = new FoodItemDTO(0, "Paneer Butter Masala", "Cottage cheese in creamy tomato gravy", true, 420, 52, 1);
        FoodItemDTO dto3 = new FoodItemDTO(0, "Veg Biryani", "Basmati rice cooked with vegetables and spices", true, 380, 52, 1);
        FoodItemDTO dto4 = new FoodItemDTO(0, "Chicken Curry", "Chicken cooked in spicy onion gravy", false, 480, 52, 1);
        FoodItemDTO dto5 = new FoodItemDTO(0, "Chicken Biryani", "Aromatic rice with marinated chicken", false, 520, 52, 1);

        List<FoodItemDTO> dtoList = Arrays.asList(dto1, dto2, dto3, dto4, dto5);

        FoodItemDTO saved1 = new FoodItemDTO(1, "Dal Fry", "Lentils cooked with mixed spices", true, 350, 52, 1);
        FoodItemDTO saved2 = new FoodItemDTO(2, "Paneer Butter Masala", "Cottage cheese in creamy tomato gravy", true, 420, 52, 1);
        FoodItemDTO saved3 = new FoodItemDTO(3, "Veg Biryani", "Basmati rice cooked with vegetables and spices", true, 380, 52, 1);
        FoodItemDTO saved4 = new FoodItemDTO(4, "Chicken Curry", "Chicken cooked in spicy onion gravy", false, 480, 52, 1);
        FoodItemDTO saved5 = new FoodItemDTO(5, "Chicken Biryani", "Aromatic rice with marinated chicken", false, 520, 52, 1);

        List<FoodItemDTO> savedList = Arrays.asList(saved1, saved2, saved3, saved4, saved5);

        when(foodCatalogueService.addBulkFoodItems(dtoList)).thenReturn(savedList);

        // When
        ResponseEntity<List<FoodItemDTO>> response = controller.addBulkFoodItems(dtoList);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).hasSize(5);
        verify(foodCatalogueService).addBulkFoodItems(dtoList);
    }
}

