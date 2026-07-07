package com.mkafka.order_service.controller

import com.mkafka.order_service.dto.OrderRequest
import com.mkafka.order_service.service.OrderService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
class OrderPageController(
    private val orderService: OrderService
) {

    @GetMapping("/")
    fun home(model: Model): String {

        model.addAttribute("orderRequest", OrderRequest())

        model.addAttribute(
            "orders",
            orderService.getAllOrders()
        )

        return "index"
    }

    @PostMapping("/create-order")
    fun createOrder(
        @ModelAttribute orderRequest: OrderRequest
    ): String {

        orderService.createOrder(orderRequest)

        return "redirect:/"
    }

}