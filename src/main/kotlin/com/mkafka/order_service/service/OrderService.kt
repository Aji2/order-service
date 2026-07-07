package com.mkafka.order_service.service

import com.mkafka.order_service.dto.OrderRequest
import com.mkafka.order_service.dto.OrderResponse

interface OrderService {

    fun createOrder(request: OrderRequest): OrderResponse

    fun getAllOrders(): List<OrderResponse>

    fun getOrderById(id: Long): OrderResponse

    fun deleteOrder(id: Long)

}