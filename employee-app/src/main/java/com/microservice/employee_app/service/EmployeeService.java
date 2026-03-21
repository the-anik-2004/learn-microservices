package com.microservice.employee_app.service;

import com.microservice.employee_app.entity.Employee;
import com.microservice.employee_app.openfeignclient.AddressOpenFeignClient;
import com.microservice.employee_app.repository.EmployeeRepository;
import com.microservice.employee_app.response.AddressResponse;
import com.microservice.employee_app.response.EmployeeResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
//import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;
    

    @Autowired
    private AddressOpenFeignClient addressOpenFeignClient;

//    @Autowired
//    private DiscoveryClient discoveryClient;
    
    @Autowired
    private LoadBalancerClient loadBalancerClient;

    @Value("${base.address-app.uri}")
    private String addressBaseUri;

    public EmployeeResponse getEmployeeById(int id){
        Employee employee=repo.findById(id).orElseThrow(
                ()-> new RuntimeException("Employee Not found With id "+ id)
        );
        EmployeeResponse employeeResponse= modelMapper.map(employee,EmployeeResponse.class);

        //------External API call----------
//        Rest Template Calling
//        AddressResponse addressResponse=restTemplate.getForObject(addressBaseUri+"/address/employee/{id}", AddressResponse.class,id);
//          AddressResponse addressResponse=callToAddressServiceViaRestTemplate(id);
          
        ResponseEntity<AddressResponse> addressResponseEntity = addressOpenFeignClient.getAddressByEmployeeId(id);
        AddressResponse addressResponse=addressResponseEntity.getBody();
        
        //        WebClient Calling
//        AddressResponse addressResponse=webClient
//                                            .get()
//                                            .uri("/address/employee/"+id)
//                                            .retrieve()
//                                            .bodyToMono(AddressResponse.class)
//                                            .block();
          

//        -----Via Feign Client----
//        ResponseEntity<AddressResponse> addressResponse=addressFeignClient.getAddressByEmployeeId(id);
//        AddressResponse response=addressResponse.getBody();
//        response.setHttpStatusCode(addressResponse.getStatusCode());

        //-------Response Arrangement
        employeeResponse.setAddressResponse(addressResponse);
//        employeeResponse.setHttpStatusCode(addressResponse.getStatusCode());
        return employeeResponse;
    }

    public List<AddressResponse> getAllAddress(){
        return addressOpenFeignClient.getAllAddress().getBody();
    }
   
    
//  public AddressResponse callToAddressServiceViaWebClient(int id) {
//	return webClient
//            .get()
//            .uri("localhost:/address/employee/"+id)
//            .retrieve()
//            .bodyToMono(AddressResponse.class)
//            .block();
//}
    
    
    public AddressResponse callToAddressServiceViaRestTemplate(int id) {
    	// ----|Discovery Client|-----
//    	List<ServiceInstance> addressInstances= discoveryClient.getInstances("address-app");
//    	ServiceInstance instance1=addressInstances.get(0);
//    	String uri=instance1.getUri().toString();
    	
    	// ----|Load Balancer Client|-----
//    	ServiceInstance instance = loadBalancerClient.choose("address-app");
//    	String uri = instance.getUri().toString();
//    	String contextPath=instance.getMetadata().get("contextPath");
//    	
//    	System.out.println("URI ---> "+uri+contextPath +" | Owned by : "+instance.getMetadata().get("owner"));
    	
//    	return restTemplate.getForObject(uri+contextPath+"/address/employee/{id}", AddressResponse.class,id);
    	
	return restTemplate.getForObject("http://ADDRESS-APP/address-app/api/address/employee/{id}", AddressResponse.class,id);

    }
    


}
