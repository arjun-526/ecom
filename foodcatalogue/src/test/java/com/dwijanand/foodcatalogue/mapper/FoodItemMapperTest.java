package com.dwijanand.foodcatalogue.mapper;

import com.dwijanand.foodcatalogue.dto.FoodItemDTO;
import com.dwijanand.foodcatalogue.entity.FoodItem;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FoodItemMapperTest {

    @Test
    void mapFoodItemDTOToFoodItem_shouldMapAllFields() {
        FoodItemDTO dto = new FoodItemDTO(10, "Pasta", "Delicious", true, 8.25, 3, 2);

        FoodItem entity = FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(dto);

        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(dto.getId());
        assertThat(entity.getItemName()).isEqualTo(dto.getItemName());
        assertThat(entity.getItemDescription()).isEqualTo(dto.getItemDescription());
        assertThat(entity.isVeg()).isEqualTo(dto.isVeg());
        assertThat(entity.getPrice()).isEqualTo(dto.getPrice());
        assertThat(entity.getRestaurantId()).isEqualTo(dto.getRestaurantId());
        assertThat(entity.getQuantity()).isEqualTo(dto.getQuantity());
    }

    @Test
    void mapFoodItemToFoodItemDTO_shouldMapAllFields() {
        FoodItem entity = new FoodItem(21, "Salad", "Fresh", true, 4.5, 5, 7);

        FoodItemDTO dto = FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(entity);

        assertThat(dto).isNotNull();
        assertThat(dto.getId()).isEqualTo(entity.getId());
        assertThat(dto.getItemName()).isEqualTo(entity.getItemName());
        assertThat(dto.getItemDescription()).isEqualTo(entity.getItemDescription());
        assertThat(dto.isVeg()).isEqualTo(entity.isVeg());
        assertThat(dto.getPrice()).isEqualTo(entity.getPrice());
        assertThat(dto.getRestaurantId()).isEqualTo(entity.getRestaurantId());
        assertThat(dto.getQuantity()).isEqualTo(entity.getQuantity());
    }

    @Test
    void mappingNullShouldReturnNull() {
        assertThat(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(null)).isNull();
        assertThat(FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(null)).isNull();
    }
}

