package com.microservice.address_app.service;

import com.microservice.address_app.entity.Address;
import com.microservice.address_app.repository.AddressRepository;
import com.microservice.address_app.response.AddressResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {
    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private ModelMapper modelMapper;

    public AddressResponse getAddressById(int id){
        Address address=addressRepo.findById(id).orElseThrow(
                ()->new RuntimeException("Address Not Found by Address id : "+ id)
        );
        return modelMapper.map(address,AddressResponse.class);
    }

    public AddressResponse getAddressByEmployeeId(int empId){
        Address address =addressRepo.findAddressByEmployeeId(empId).orElseThrow(
                ()->new RuntimeException("Address Not Found by Employee id : "+ empId)
        );
        return modelMapper.map(address,AddressResponse.class);
    }

    public List<AddressResponse> getAllAddresses(){
        List<Address> addresses=addressRepo.findAll();
        return addresses
                .stream()
                .map(address->modelMapper.map(address,AddressResponse.class))
                .toList();
    }
}
