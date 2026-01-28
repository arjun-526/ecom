package com.dwijanand.order.service;

import com.dwijanand.order.config.CommonConfig;
import com.dwijanand.order.dto.OrderDTO;
import com.dwijanand.order.dto.OrderDTOFromFE;
import com.dwijanand.order.dto.UserDTO;
import com.dwijanand.order.entity.Order;
import com.dwijanand.order.mapper.OrderMapper;
import com.dwijanand.order.repo.OrderRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final SequenceGenerator sequenceGenerator;
    private final CommonConfig commonConfig;
    private final RestClient.Builder restClientBuilder;

    public OrderDTO saveOrderInDb(OrderDTOFromFE orderDetails) {
     Integer newOrderId = sequenceGenerator.generateNextOrderId();
        UserDTO userDTO = fetchUserDetailsFromUserId(orderDetails.getUserId());
        Order orderToBeSaved = new Order(newOrderId, orderDetails.getFoodItemList(), userDTO, orderDetails.getRestaurant());
        return OrderMapper.INSTANCE.mapOrdertoOrderDTO(orderRepo.save(orderToBeSaved));
    }

    private UserDTO fetchUserDetailsFromUserId(Integer userId) {
        RestClient restClient = restClientBuilder.build();
        String url = commonConfig.getUserServiceBaseUrl() + userId;
        return restClient.get().uri(url).retrieve().body(UserDTO.class);
    }
}
