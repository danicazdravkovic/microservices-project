package com.masterproject.orderservice.controller;

import com.masterproject.orderservice.dto.OrderRequest;
import com.masterproject.orderservice.service.OrderService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @CircuitBreaker(name="inventory",fallbackMethod = "fallbackMethod")
    //CircuitBreaker pattern ce se primenjivati svaki put kad se pozove ova metoda
    @TimeLimiter(name="inventory")
    //invenotry je ime koje je def u porperty fajlu
    @Retry(name="inventory")
    public CompletableFuture<String> placeOrder(@RequestBody OrderRequest orderRequest){

        return CompletableFuture.supplyAsync(()->orderService.placeOrder(orderRequest));
    }


    //prima OrderRequest kao i placeOrder metoda jer se za nju vezuje, ali i exception jer ta metoda moze
    //da baci i exception
    public CompletableFuture<String> fallbackMethod(OrderRequest orderRequest,RuntimeException runtimeException){
    return CompletableFuture.supplyAsync(()->"Something went wrong! Please try again later.");
//    kada se desi exception metode placeOrder vraca se ova poruka
        //ova poruka se prikazuje i kada se pozove metoda placeOrder a inventory service ne radi
    }
}
