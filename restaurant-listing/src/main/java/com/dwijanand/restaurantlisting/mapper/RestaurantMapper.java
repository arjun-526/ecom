package com.dwijanand.restaurantlisting.mapper;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import com.dwijanand.restaurantlisting.entity.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RestaurantMapper {

    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    Restaurant restaurantDTOToRestaurant(RestaurantDTO restaurantDTO);
    RestaurantDTO restaurantToRestaurantDTO(Restaurant restaurant);
}
