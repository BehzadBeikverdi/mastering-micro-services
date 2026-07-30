package com.stringwavetech.ecommerce.kafka.order;

import java.math.BigDecimal;

public record ProductModel(

        Integer productId,
        String name,
        String description,
        BigDecimal price,
        double quantity
) {
}
