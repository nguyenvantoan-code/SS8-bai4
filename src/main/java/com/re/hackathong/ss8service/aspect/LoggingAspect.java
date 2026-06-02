package com.re.hackathong.ss8service.aspect;

import com.re.hackathong.ss8service.entity.InventoryLog;
import com.re.hackathong.ss8service.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning(
            pointcut =
                    "execution(* com.example.inventory.service.ProductService.stockIn(..)) "
                            + "&& args(sku, quantity, username, role)"
    )
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role) {

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_IN");

        log.setDetail(
                "Quantity changed: " + quantity);

        logRepository.save(log);
    }

    @AfterReturning(
            pointcut =
                    "execution(* com.example.inventory.service.ProductService.stockOut(..)) "
                            + "&& args(sku, quantity, username, role)"
    )
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role) {

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_OUT");

        log.setDetail(
                "Quantity changed: " + quantity);

        logRepository.save(log);
    }
}