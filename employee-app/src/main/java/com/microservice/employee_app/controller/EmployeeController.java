package com.microservice.employee_app.controller;

import com.microservice.employee_app.response.AddressResponse;
import com.microservice.employee_app.response.EmployeeResponse;
import com.microservice.employee_app.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public String getDefaultEmployee(){
        return "Employee Service : OK";
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable int id){
        EmployeeResponse response= service.getEmployeeById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/addresses")
    public ResponseEntity<List<AddressResponse>> getAllAddressesOfEmployee(){
        List<AddressResponse> response=service.getAllAddress();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
