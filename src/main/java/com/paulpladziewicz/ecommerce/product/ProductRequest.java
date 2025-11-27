package com.paulpladziewicz.ecommerce.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(

    @NotBlank(message = "Product name is required.")
    @Size(max = 255, message = "Name must be at most 255 characters.")
    String name,

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.00", inclusive = true, message = "Price must be positive.")
    @Digits(integer = 17, fraction = 2, message = "Price must be a valid monetary amount.")
    BigDecimal price

) {}
