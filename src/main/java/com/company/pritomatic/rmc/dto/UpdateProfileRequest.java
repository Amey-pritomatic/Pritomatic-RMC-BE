package com.company.pritomatic.rmc.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String fname;
    private String lname;
    private String phone;
    private String email;
    private String password;
}
