package com.dwijanand.order.controller;

import com.dwijanand.order.dto.OrderDTO;
import com.dwijanand.order.dto.OrderDTOFromFE;
import com.dwijanand.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
@CrossOrigin
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDTO> saveOrder(@RequestBody OrderDTOFromFE orderDetails) {
        OrderDTO orderDTO = orderService.saveOrderInDb(orderDetails);
        return new ResponseEntity<>(orderDTO, HttpStatus.CREATED);
    }
}
