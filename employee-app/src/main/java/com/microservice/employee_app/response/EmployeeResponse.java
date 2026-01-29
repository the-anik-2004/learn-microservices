package com.microservice.employee_app.response;

import org.springframework.http.HttpStatusCode;

public class EmployeeResponse {
    private int id;
    private String bloodGroup;
    private String email;
    private String name;
    private AddressResponse addressResponse;
//    private HttpStatusCode httpStatusCode;
//
//    public HttpStatusCode getHttpStatusCode() {
//        return httpStatusCode;
//    }
//
//    public void setHttpStatusCode(HttpStatusCode httpStatusCode) {
//        this.httpStatusCode = httpStatusCode;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AddressResponse getAddressResponse() {
        return addressResponse;
    }

    public void setAddressResponse(AddressResponse addressResponse) {
        this.addressResponse = addressResponse;
    }
}
