package com.stringwavetech.ecommerce.kafka.order;

public record CustomerModel(

        String id,
        String firstname,
        String lastname,
        String email
) {
}
