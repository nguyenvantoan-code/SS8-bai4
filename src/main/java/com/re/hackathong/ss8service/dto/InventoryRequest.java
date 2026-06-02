package com.re.hackathong.ss8service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class InventoryRequest {

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Quantity phải > 0")
    private Integer quantity;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}