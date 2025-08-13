package com.sakhiya.investment.clientmanagement;

import java.util.Date;
import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;


@Entity 
@Table(name = "portfolio")

public class Client {
    // auto generate primary key
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private  UUID clientId;
    @NotNull
    private String firstName;
    private String surname;
    private LocalDate DOB;
    private String address;
    private String postCode;
    private String telephone;
    private String email;
    private Boolean active;
    private String nationalInsuranceNumber;
    public UUID getClientId() {
        return clientId;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getSurname() {
        return surname;
    }
    public LocalDate getDOB() {
        return DOB;
    }
    public String getAddress() {
        return address;
    }
    public String getPostCode() {
        return postCode;
    }
    public String getTelephone() {
        return telephone;
    }
    public String getEmail() {
        return email;
    }
    public Boolean getActive() {
        return active;
    }
    public String getNationalInsuranceNumber() {
        return nationalInsuranceNumber;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public void setDOB(LocalDate dOB) {
        DOB = dOB;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }
    public void setNationalInsuranceNumber(String nationalInsuranceNumber) {
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }






}
