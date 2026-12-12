package com.company.pritomatic.rmc.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private Long uid;
    private String fname;
    private String lname;
    private String username;
    private String email;
    private String role;
}
