package com.company.pritomatic.rmc.dto;

import lombok.Data;

@Data
public class ForgotPasswordRequest {

    private String usernameOrEmail;
    private String newPassword;
}
