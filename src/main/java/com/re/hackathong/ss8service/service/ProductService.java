package com.re.hackathong.ss8service.service;

import com.re.hackathong.ss8service.entity.Product;
import com.re.hackathong.ss8service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role) {

        int updated =
                productRepository.stockIn(sku, quantity);

        if(updated == 0){
            throw new RuntimeException("Không tìm thấy SKU");
        }
    }

    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role) {

        int updated =
                productRepository.stockOut(sku, quantity);

        if(updated == 0){
            throw new RuntimeException(
                    "Không đủ số lượng hoặc SKU không tồn tại");
        }
    }

    public String inspectInventory(
            String username,
            String role) {

        List<Product> products =
                productRepository.findAll();

        int totalQty =
                products.stream()
                        .mapToInt(Product::getQuantity)
                        .sum();

        double totalValue =
                products.stream()
                        .mapToDouble(
                                p -> p.getQuantity()*p.getPrice())
                        .sum();

        return "Total Quantity = "
                + totalQty
                + ", Total Value = "
                + totalValue;
    }

    public void deleteProduct(
            Long id,
            String username,
            String role) {

        productRepository.deleteById(id);
    }
}