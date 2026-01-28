package com.dwijanand.restaurantlisting.service.impl;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import com.dwijanand.restaurantlisting.entity.Restaurant;
import com.dwijanand.restaurantlisting.repository.RestaurantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RestaurantServiceImplTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    private RestaurantServiceImpl restaurantService;

    @BeforeEach
    void setUp() {
        restaurantService = new RestaurantServiceImpl(restaurantRepository);
    }

    @Test
    void findAllRestaurants_returnsMappedDTOs() {
        Restaurant r = new Restaurant(1, "Name1", "Addr1", "City1", "Desc1");
        when(restaurantRepository.findAll()).thenReturn(List.of(r));

        List<RestaurantDTO> result = restaurantService.findAllRestaurants();

        assertNotNull(result);
        assertEquals(1, result.size());
        RestaurantDTO dto = result.get(0);
        assertEquals(1, dto.getId());
        assertEquals("Name1", dto.getName());
        assertEquals("Addr1", dto.getAddress());
        assertEquals("City1", dto.getCity());
        assertEquals("Desc1", dto.getRestaurantDescription());
    }

    @Test
    void findAllRestaurants_emptyList() {
        when(restaurantRepository.findAll()).thenReturn(List.of());

        List<RestaurantDTO> result = restaurantService.findAllRestaurants();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void addRestaurant_savesAndReturnsDTO() {
        RestaurantDTO input = new RestaurantDTO(0, "New", "A", "C", "D");
        Restaurant saved = new Restaurant(5, "New", "A", "C", "D");
        when(restaurantRepository.save(any(Restaurant.class))).thenReturn(saved);

        RestaurantDTO result = restaurantService.addRestaurant(input);

        assertNotNull(result);
        assertEquals(5, result.getId());
        assertEquals("New", result.getName());
    }

    @Test
    void fetchRestaurantById_found_returnsOkBody() {
        Restaurant r = new Restaurant(2, "F", "B", "City", "Desc");
        when(restaurantRepository.findById(2)).thenReturn(Optional.of(r));

        var response = restaurantService.fetchRestaurantById(2);

        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        RestaurantDTO dto = response.getBody();
        assertNotNull(dto);
        assertEquals(2, dto.getId());
        assertEquals("F", dto.getName());
    }

    @Test
    void fetchRestaurantById_notFound_returns404() {
        when(restaurantRepository.findById(99)).thenReturn(Optional.empty());

        var response = restaurantService.fetchRestaurantById(99);

        assertNotNull(response);
        assertEquals(404, response.getStatusCodeValue());
        assertNull(response.getBody());
    }

    @Test
    void addRestaurants_savesAllAndReturnsDTOs() {
        RestaurantDTO rDto = new RestaurantDTO(0, "Batch", "Addr", "City", "Desc");
        Restaurant toSave = new Restaurant(0, "Batch", "Addr", "City", "Desc");
        Restaurant saved = new Restaurant(10, "Batch", "Addr", "City", "Desc");

        when(restaurantRepository.saveAll(any())).thenReturn(List.of(saved));

        List<RestaurantDTO> result = restaurantService.addRestaurants(List.of(rDto));

        assertNotNull(result);
        assertEquals(1, result.size());
        RestaurantDTO out = result.get(0);
        assertEquals(10, out.getId());
        assertEquals("Batch", out.getName());
    }
}

