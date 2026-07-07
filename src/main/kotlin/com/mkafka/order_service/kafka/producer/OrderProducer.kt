package com.mkafka.order_service.kafka.producer

import com.mkafka.order_service.kafka.event.OrderCreatedEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Service

@Service
class OrderProducer(

    private val kafkaTemplate: KafkaTemplate<String, OrderCreatedEvent>

) {

    private val logger = LoggerFactory.getLogger(javaClass)

    companion object {

        const val TOPIC = "order-created"
    }

    fun publish(event: OrderCreatedEvent) {

        kafkaTemplate
            .send(TOPIC, event.orderId.toString(), event)
            .whenComplete { result, ex ->

                if (ex != null) {

                    logger.error(
                        "Failed to publish order {}",
                        event.orderId,
                        ex
                    )

                } else {

                    logger.info(
                        "Order {} published successfully. Partition={}, Offset={}",
                        event.orderId,
                        result.recordMetadata.partition(),
                        result.recordMetadata.offset()
                    )

                }
            }
    }
}