package com.re.hackathong.ss8service.controller;

import com.re.hackathong.ss8service.dto.InventoryRequest;
import com.re.hackathong.ss8service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @Valid @RequestBody InventoryRequest request,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role);

        return ResponseEntity.ok("Stock In Success");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @Valid @RequestBody InventoryRequest request,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role);

        return ResponseEntity.ok("Stock Out Success");
    }

    @GetMapping("/inspect")
    public ResponseEntity<String> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        return ResponseEntity.ok(
                productService.inspectInventory(
                        username,
                        role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        productService.deleteProduct(
                id,
                username,
                role);

        return ResponseEntity.ok("Deleted");
    }
}