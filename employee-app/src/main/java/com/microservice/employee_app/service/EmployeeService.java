package com.microservice.employee_app.service;

import com.microservice.employee_app.entity.Employee;
import com.microservice.employee_app.feignclient.AddressFeignClient;
import com.microservice.employee_app.repository.EmployeeRepository;
import com.microservice.employee_app.response.AddressResponse;
import com.microservice.employee_app.response.EmployeeResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    @Autowired
    private ModelMapper modelMapper;
//    @Autowired
//    private RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;

    @Autowired
    private AddressFeignClient addressFeignClient;


    @Value("${base.address-app.uri}")
    private String addressBaseUri;

    public EmployeeResponse getEmployeeById(int id){
        Employee employee=repo.findById(id).orElseThrow(
                ()-> new RuntimeException("Employee Not found With id "+ id)
        );
        EmployeeResponse employeeResponse= modelMapper.map(employee,EmployeeResponse.class);

//        AddressResponse addressResponse=restTemplate.getForObject(addressBaseUri+"/address/employee/{id}", AddressResponse.class,id);
//        AddressResponse addressResponse=webClient
//                                            .get()
//                                            .uri("/address/employee/"+id)
//                                            .retrieve()
//                                            .bodyToMono(AddressResponse.class)
//                                            .block();

        //------External API call----------
        ResponseEntity<AddressResponse> addressResponse=addressFeignClient.getAddressByEmployeeId(id);
        AddressResponse response=addressResponse.getBody();
//        response.setHttpStatusCode(addressResponse.getStatusCode());

        //-------Response Arrangement
        employeeResponse.setAddressResponse(response);
//        employeeResponse.setHttpStatusCode(addressResponse.getStatusCode());
        return employeeResponse;
    }

    public List<AddressResponse> getAllAddress(){
        return addressFeignClient.getAllAddress().getBody();
    }

}
