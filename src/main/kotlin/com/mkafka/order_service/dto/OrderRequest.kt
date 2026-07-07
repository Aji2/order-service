package com.mkafka.order_service.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import java.math.BigDecimal

data class OrderRequest(

    @field:NotBlank
    var customerName: String = "",

    @field:NotBlank
    var productName: String = "",

    @field:Min(1)
    var quantity: Int = 1,

    @field:Positive
    var price: BigDecimal = BigDecimal.ZERO
)