package com.mainprofile.shoppinglist.controller;

import com.mainprofile.shoppinglist.model.Product;
import com.mainprofile.shoppinglist.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping()
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> allProducts= productService.getAllProducts();
        return ResponseEntity.ok(allProducts);
    }


    // TODO 9: Annotate this method with @GetMapping("/{id}") to map it to GET requests with an ID parameter.
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.addProduct(product));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product product = productService.updateProduct(id , productDetails);
        if( product != null){
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        String str = productService.deleteProduct(id);
        if (str.startsWith("Product not")){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(str);
    }
}
