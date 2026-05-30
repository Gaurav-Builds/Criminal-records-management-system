package com.criminalmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "FIR")
public class FirEntity {
    @Id
    @Column(name = "FIRNo", nullable = false, unique = true)
    private String firNo;

    @Column(name = "Date")
    private String date;

    @ManyToOne
    @JoinColumn(name = "CriminalID", referencedColumnName = "criminalNo")
    private CriminalEntity criminal;

    @Column(name = "name")
    private String criminalName;

    @Column(name = "aliase")
    private String alias;

    @Column(name = "crime")
    private String crime;

    @Column(name = "gender")
    private String gender;

    @Column(name = "address")
    private String address;

    @Column(name = "aadhaar")
    private String aadhaar;

    @Column(name = "Image")
    private String imagePath;

    public FirEntity() {
    }

    public FirEntity(String firNo, String date, CriminalEntity criminal, String criminalName, String alias, String crime, String gender, String address, String aadhaar, String imagePath) {
        this.firNo = firNo;
        this.date = date;
        this.criminal = criminal;
        this.criminalName = criminalName;
        this.alias = alias;
        this.crime = crime;
        this.gender = gender;
        this.address = address;
        this.aadhaar = aadhaar;
        this.imagePath = imagePath;
    }

    public String getFirNo() {
        return firNo;
    }

    public void setFirNo(String firNo) {
        this.firNo = firNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public CriminalEntity getCriminal() {
        return criminal;
    }

    public void setCriminal(CriminalEntity criminal) {
        this.criminal = criminal;
    }

    public String getCriminalName() {
        return criminalName;
    }

    public void setCriminalName(String criminalName) {
        this.criminalName = criminalName;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getCrime() {
        return crime;
    }

    public void setCrime(String crime) {
        this.crime = crime;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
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
