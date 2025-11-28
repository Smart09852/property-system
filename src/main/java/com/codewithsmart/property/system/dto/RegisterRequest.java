package com.codewithsmart.property.system.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String fullNAme;
    private String email;
    private String password;

}
