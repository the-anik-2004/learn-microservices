package com.microservice.address_app.controller;

import com.microservice.address_app.response.AddressResponse;
import com.microservice.address_app.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @Autowired
    private Environment environment;

    @GetMapping
    public String getAddress() {
        return "Martin Burn 1, New Town DLF gate 2";
    }

    @GetMapping("/all")
    public ResponseEntity<List<AddressResponse>> findAllAddress(){
        return ResponseEntity.status(HttpStatus.OK).body(addressService.getAllAddresses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponse> getAddressById(@PathVariable int id){
        AddressResponse response=addressService.getAddressById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/employee/{eid}")
    public ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable int eid){
        AddressResponse response=addressService.getAddressByEmployeeId(eid);
        String port =environment.getProperty("local.server.port");
        System.out.println("PORT  : "+port);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
