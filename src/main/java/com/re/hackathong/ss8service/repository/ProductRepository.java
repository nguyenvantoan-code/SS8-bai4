package com.re.hackathong.ss8service.repository;

import com.re.hackathong.ss8service.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.quantity = p.quantity + :qty
        WHERE p.sku = :sku
    """)
    int stockIn(String sku, Integer qty);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.quantity = p.quantity - :qty
        WHERE p.sku = :sku
          AND p.quantity >= :qty
    """)
    int stockOut(String sku, Integer qty);
}