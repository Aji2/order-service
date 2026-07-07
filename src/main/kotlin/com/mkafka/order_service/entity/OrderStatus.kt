package com.mkafka.order_service.entity

enum class OrderStatus {
    CREATED,
    PROCESSING,
    COMPLETED,
    CANCELLED
}