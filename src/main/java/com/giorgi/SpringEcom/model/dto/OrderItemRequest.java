package com.giorgi.SpringEcom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) { }
