package com.microservice.employee_app.openfeignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservice.employee_app.response.AddressResponse;



@FeignClient(name="ADDRESS-APP",path="/address-app/api")
public interface AddressOpenFeignClient {
	
	   @GetMapping("address/employee/{eid}")
	    public ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable int eid);
	   
	    @GetMapping("/address/all")
	    ResponseEntity<List<AddressResponse>> getAllAddress();
}