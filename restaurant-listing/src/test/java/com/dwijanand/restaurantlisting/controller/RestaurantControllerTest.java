// ...existing code...
package com.dwijanand.restaurantlisting.controller;

import com.dwijanand.restaurantlisting.dto.RestaurantDTO;
import com.dwijanand.restaurantlisting.service.RestaurantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RestaurantControllerTest {

    private MockMvc mockMvc;

    @Mock
    private RestaurantService restaurantService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        RestaurantController controller = new RestaurantController(restaurantService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void getAllRestaurants_returnsList() throws Exception {
        List<RestaurantDTO> list = List.of(new RestaurantDTO(1, "R1", "Addr1", "City1", "Desc1"));
        when(restaurantService.findAllRestaurants()).thenReturn(list);

        mockMvc.perform(get("/restaurant/fetchAllRestaurants"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(list)));
    }

    @Test
    void getAllRestaurants_returnsEmptyList() throws Exception {
        when(restaurantService.findAllRestaurants()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/restaurant/fetchAllRestaurants"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(Collections.emptyList())));
    }

    @Test
    void saveRestaurant_returnsCreated() throws Exception {
        RestaurantDTO input = new RestaurantDTO(0, "R2", "Addr2", "City2", "Desc2");
        RestaurantDTO saved = new RestaurantDTO(2, "R2", "Addr2", "City2", "Desc2");
        when(restaurantService.addRestaurant(any(RestaurantDTO.class))).thenReturn(saved);

        mockMvc.perform(post("/restaurant/addRestaurant")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(saved)));
    }

    @Test
    void saveRestaurants_returnsCreatedList() throws Exception {
        List<RestaurantDTO> input = List.of(new RestaurantDTO(0, "R3", "Addr3", "City3", "Desc3"));
        List<RestaurantDTO> saved = List.of(new RestaurantDTO(3, "R3", "Addr3", "City3", "Desc3"));
        when(restaurantService.addRestaurants(any())).thenReturn(saved);

        mockMvc.perform(post("/restaurant/addRestaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(saved)));
    }

    @Test
    void fetchById_found_returnsOk() throws Exception {
        RestaurantDTO dto = new RestaurantDTO(4, "R4", "Addr4", "City4", "Desc4");
        when(restaurantService.fetchRestaurantById(4)).thenReturn(ResponseEntity.ok(dto));

        mockMvc.perform(get("/restaurant/fetchById/4"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(dto)));
    }

    @Test
    void fetchById_notFound_returns404() throws Exception {
        when(restaurantService.fetchRestaurantById(99)).thenReturn(ResponseEntity.notFound().build());

        mockMvc.perform(get("/restaurant/fetchById/99"))
                .andExpect(status().isNotFound());
    }
}

