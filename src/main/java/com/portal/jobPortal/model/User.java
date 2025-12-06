package com.portal.jobPortal.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @JsonProperty(value = "userId")
    private String userid;

    private String name;
    private String email;
    private String password;
    private String role;
    private String gender;
    private String phone;
    private String city;
    private String country;
}
