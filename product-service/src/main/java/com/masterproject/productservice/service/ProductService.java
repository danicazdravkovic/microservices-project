package com.masterproject.productservice.service;

import com.masterproject.productservice.dto.ProductRequest;
import com.masterproject.productservice.dto.ProductResponse;
import com.masterproject.productservice.model.Product;
import com.masterproject.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

//    public ProductService (ProductRepository productRepository){
//        this.productRepository=productRepository;
//    } umesto ovoga se koristi anotacija @RequiredArgsConstructor koji kreira konstruktor sa svim required poljima

    public void createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build(); //mapiranje iz dto u entity preko bildera, na ovaj nacin je kreirana nova instanca

        productRepository.save(product);
        log.info("Product {} is saved", product.getId());//radi uz pomoc @Slf4j anotacije
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();

//        products.stream().map(product -> mapToProductResponse(product)); ova lambda metoda moze da se zameni sa referencom dole
        //isto je znacenje
        return products.stream().map(this::mapToProductResponse).toList();
    }

    private ProductResponse mapToProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }
}
