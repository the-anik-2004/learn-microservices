package com.microservice.employee_app.feignclient;

import com.microservice.employee_app.response.AddressResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//http://localhost:8080/employee-app/api/employee/id
@FeignClient(name="addressFC",url="http://localhost:8081",path="/address-app/api")
public interface AddressFeignClient {//proxy methods

    @GetMapping("/address/employee/{eid}")
    ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable("eid") int id);

    @GetMapping("/address/all")
    ResponseEntity<List<AddressResponse>> getAllAddress();
}
