package com.dwijanand.order.entity;

import com.dwijanand.order.dto.FoodItemDTO;
import com.dwijanand.order.dto.Restaurant;
import com.dwijanand.order.dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("/order")
public class Order {

    private Integer orderId;
    private List<FoodItemDTO> foodItemList;
    private UserDTO userDTO;
    private Restaurant restaurant;

}
