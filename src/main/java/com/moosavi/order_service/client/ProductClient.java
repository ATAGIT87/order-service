package com.moosavi.order_service.client;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.moosavi.order_service.dto.ProductResponse;

@Component
public class ProductClient {
    private final RestClient restClient;

    public ProductClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public ProductResponse getProductById(UUID productId) {
        return  restClient.get()
                .uri("api/products/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);
    }
}
