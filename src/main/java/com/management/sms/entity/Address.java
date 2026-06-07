package com.management.sms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String addrType;   // PERMANENT, CORRESPONDENCE, CURRENT
    private String street;
    private String city;
    private String state;
    private String pin;
    private String country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stu_id")
    private Student student;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}
