package com.mkafka.order_service.kafka.event

import java.math.BigDecimal

data class OrderCreatedEvent(

    val orderId: Long,

    val customerName: String,

    val productName: String,

    val quantity: Int,

    val price: BigDecimal
)