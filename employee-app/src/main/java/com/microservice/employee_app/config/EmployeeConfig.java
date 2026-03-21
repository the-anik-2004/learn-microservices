package com.microservice.employee_app.config;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;


@Configuration
public class EmployeeConfig {
    @Value("${base.address-app.uri}")
    private String addressBaseUri;

    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }

    @Bean
    @LoadBalanced
    public RestTemplate getRestTemplate(){return  new RestTemplate();}

//    @Bean
//    public WebClient webClient() {
//        return WebClient.builder()
//                .baseUrl(addressBaseUri)
//                .build();
//    }
}