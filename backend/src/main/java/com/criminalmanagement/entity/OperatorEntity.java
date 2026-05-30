package com.criminalmanagement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Operator")
public class OperatorEntity {
    @Id
    @Column(name = "OperatorUser", nullable = false, unique = true)
    private String username;

    @Column(name = "OperatorName", nullable = false)
    private String name;

    @Column(name = "Password", nullable = false)
    private String password;

    @Column(name = "Image")
    private String imagePath;

    public OperatorEntity() {
    }

    public OperatorEntity(String username, String name, String password, String imagePath) {
        this.username = username;
        this.name = name;
        this.password = password;
        this.imagePath = imagePath;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}
