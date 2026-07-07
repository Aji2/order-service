package com.mkafka.order_service.controller

import com.mkafka.order_service.dto.OrderRequest
import com.mkafka.order_service.dto.OrderResponse
import com.mkafka.order_service.service.OrderService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(
        @Valid @RequestBody request: OrderRequest
    ): OrderResponse {
        return orderService.createOrder(request)
    }

    @GetMapping
    fun getAllOrders(): List<OrderResponse> {
        return orderService.getAllOrders()
    }

    @GetMapping("/{id}")
    fun getOrderById(
        @PathVariable id: Long
    ): OrderResponse {
        return orderService.getOrderById(id)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteOrder(
        @PathVariable id: Long
    ) {
        orderService.deleteOrder(id)
    }
}