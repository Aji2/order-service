package com.mkafka.order_service.kafka.config
import com.mkafka.order_service.kafka.event.OrderCreatedEvent
import org.springframework.boot.autoconfigure.kafka.KafkaProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.core.DefaultKafkaProducerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.core.ProducerFactory

@Configuration
class KafkaProducerConfig {

    @Bean
    fun producerFactory(
        kafkaProperties: KafkaProperties
    ): ProducerFactory<String, OrderCreatedEvent> {

        return DefaultKafkaProducerFactory(
            kafkaProperties.buildProducerProperties()
        )
    }

    @Bean
    fun kafkaTemplate(
        producerFactory: ProducerFactory<String, OrderCreatedEvent>
    ): KafkaTemplate<String, OrderCreatedEvent> {

        return KafkaTemplate(producerFactory)
    }
}