package com.criminalmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Criminal")
public class CriminalEntity {
    @Id
    @Column(name = "criminalNo", nullable = false, unique = true)
    private String criminalNo;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "aadhaar")
    private String aadhaar;

    @Column(name = "Image")
    private String imagePath;

    public CriminalEntity() {
    }

    public CriminalEntity(String criminalNo, String name, String address, String aadhaar, String imagePath) {
        this.criminalNo = criminalNo;
        this.name = name;
        this.address = address;
        this.aadhaar = aadhaar;
        this.imagePath = imagePath;
    }

    public String getCriminalNo() {
        return criminalNo;
    }

    public void setCriminalNo(String criminalNo) {
        this.criminalNo = criminalNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAadhaar() {
        return aadhaar;
    }

    public void setAadhaar(String aadhaar) {
        this.aadhaar = aadhaar;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
