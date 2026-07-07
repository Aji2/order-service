package com.mkafka.order_service.dto

import com.mkafka.order_service.entity.OrderStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class OrderResponse(

    val id: Long?,

    val customerName: String,

    val productName: String,

    val quantity: Int,

    val price: BigDecimal,

    val status: OrderStatus,

    val createdAt: LocalDateTime
)