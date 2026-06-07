package com.management.sms.dto.request;

import jakarta.validation.constraints.NotBlank;

public class AddressRequest {

    @NotBlank(message = "Address type is needed")
    private String addrType;

    @NotBlank(message = "Street can't be empty")
    private String street;

    private String city;
    private String state;
    private String pin;
    private String country;

    public String getAddrType() { return addrType; }
    public void setAddrType(String addrType) { this.addrType = addrType; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
