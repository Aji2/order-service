package com.mkafka.order_service.service

import com.mkafka.order_service.dto.OrderRequest
import com.mkafka.order_service.dto.OrderResponse
import com.mkafka.order_service.entity.Order
import com.mkafka.order_service.entity.OrderStatus
import com.mkafka.order_service.kafka.event.OrderCreatedEvent
import com.mkafka.order_service.kafka.producer.OrderProducer
import com.mkafka.order_service.repository.OrderRepository
import org.springframework.stereotype.Service

@Service
class OrderServiceImpl(
    private val repository: OrderRepository,
    private val orderProducer: OrderProducer
) : OrderService {
    override fun createOrder(request: OrderRequest): OrderResponse {

        val order = Order(
            customerName = request.customerName,
            productName = request.productName,
            quantity = request.quantity,
            price = request.price,
            status = OrderStatus.CREATED
        )

        val savedOrder = repository.save(order)

        val event = OrderCreatedEvent(
            orderId = savedOrder.id!!,
            customerName = savedOrder.customerName,
            productName = savedOrder.productName,
            quantity = savedOrder.quantity,
            price = savedOrder.price
        )

        orderProducer.publish(event)

        return toResponse(savedOrder)
    }

    override fun getAllOrders(): List<OrderResponse> {
        return repository.findAll().map { toResponse(it) }
    }

    override fun getOrderById(id: Long): OrderResponse {

        val order = repository.findById(id)
            .orElseThrow {
                RuntimeException("Order not found with id $id")
            }

        return toResponse(order)
    }

    override fun deleteOrder(id: Long) {

        if (!repository.existsById(id)) {
            throw RuntimeException("Order not found with id $id")
        }

        repository.deleteById(id)
    }

    private fun toResponse(order: Order): OrderResponse {

        return OrderResponse(
            id = order.id,
            customerName = order.customerName,
            productName = order.productName,
            quantity = order.quantity,
            price = order.price,
            status = order.status,
            createdAt = order.createdAt
        )
    }
}