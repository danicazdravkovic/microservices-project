package com.masterproject.orderservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    //loadBalanced anotacija omogucava povezivanje za 1 inventory servis ukoliko ih ima vise
    public WebClient.Builder webClientBuilder(){
        return WebClient.builder();
    }
//    @Bean
//    public WebClient webClient(){
//        return WebClient.builder().build();
//    }

}
