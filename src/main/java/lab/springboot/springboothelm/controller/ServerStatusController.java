package lab.springboot.springboothelm.controller;


import lab.springboot.springboothelm.model.ProductCommerceResponse;
import lab.springboot.springboothelm.orm.dao.CommerceProductDao;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class ServerStatusController {

    private final CommerceProductDao commerceProductDao;

    public ServerStatusController(CommerceProductDao commerceProductDao) {
        this.commerceProductDao = commerceProductDao;
    }

    @GetMapping("/status")
    public Map<String, Object> serverStatus() {
        return Map.of("status", "running",
                "traceId", UUID.randomUUID().toString(),
                "timestamp", System.currentTimeMillis(),
                "podName", System.getenv("POD_NAME")
        );
    }

    @GetMapping("/commerce-product/{id}")
    public ResponseEntity<ProductCommerceResponse> commerceProduct(@PathVariable String id) {
        var commerceProduct = Optional.of(commerceProductDao.findById(Long.valueOf(id))).orElse(null);
        return commerceProduct.map(product -> ResponseEntity.ok(ProductCommerceResponse.builder()
                .commerceProducts(List.of(product))
                .responseTime(System.currentTimeMillis())
                .traceId(UUID.randomUUID().toString())
                .build())).orElseGet(() -> ResponseEntity.badRequest().body(ProductCommerceResponse.builder()
                .traceId(UUID.randomUUID().toString())
                .responseTime(System.currentTimeMillis())
                .commerceProducts(List.of())
                .build()));
    }

    @GetMapping("/commerce-products")
    public ResponseEntity<ProductCommerceResponse> commerceProducts() {
        var commerceProducts = Optional.of(commerceProductDao.findAll()).orElse(Collections.emptyList());
        if (commerceProducts.isEmpty()) {
            return ResponseEntity.badRequest().body(ProductCommerceResponse.builder()
                    .traceId(UUID.randomUUID().toString())
                    .responseTime(System.currentTimeMillis())
                    .commerceProducts(List.of()).build());
        }
        return ResponseEntity.ok().body(ProductCommerceResponse.builder()
                .commerceProducts(commerceProducts)
                .responseTime(System.currentTimeMillis())
                .traceId(UUID.randomUUID().toString())
                .build());
    }
}
