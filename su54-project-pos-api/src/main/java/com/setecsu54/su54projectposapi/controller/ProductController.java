package com.setecsu54.su54projectposapi.controller;

import com.setecsu54.su54projectposapi.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/product")
public class ProductController {
    @Autowired
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/")
    public ResponseEntity<?> getAllProduct() {
        var products=this.productService.getAllProduct();
        return ResponseEntity.ok(products);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findProductById(@PathVariable int id) {
        var products = this.productService.findProductById(id);
        return ResponseEntity.ok(products);
    }
    @PostMapping(value = "",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createProduct(
            @RequestParam("name")
            String name, @RequestParam("barcode")
            long barcode, @RequestParam("sellPrice")
            double sellPrice, @RequestParam("unitInstock")
            int unitInstock, @RequestParam("categoryId")
            int categoryId, @RequestParam(value ="file", required = false) MultipartFile file) throws IOException {
            this.productService.createProduct(name,barcode,
                 sellPrice,unitInstock,categoryId,file);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Product created successfully");
            return ResponseEntity.ok(response);
    }
    @PutMapping(value = "{id}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?>updateProductById(@PathVariable int id,
                                              @RequestParam("name")
                                              String name, @RequestParam("barcode")
                                                  long barcode, @RequestParam("sellPrice")
                                                  double sellPrice, @RequestParam("unitInstock")
                                                  int unitInstock, @RequestParam("categoryId")
                                                  int categoryId, @RequestParam(value ="file", required = false) MultipartFile file) throws IOException {
                                                var product=this.productService.updateProductById(id,name,barcode,
                                                sellPrice,unitInstock,categoryId,file);
                                                Map<String, Object> response = new HashMap<>();
                                                response.put("message", "Product updated successfully");
                                                response.put("data",product);
                                                return ResponseEntity.ok(response);

    }
    @DeleteMapping("/id")
    public ResponseEntity<?> deleteProductById(@PathVariable int id) throws IOException {
        this.productService.deleteProductById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Product deleted successfully");
        return ResponseEntity.ok(response);
    }
}
