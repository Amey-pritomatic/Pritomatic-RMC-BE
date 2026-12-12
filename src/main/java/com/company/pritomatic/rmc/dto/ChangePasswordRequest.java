package com.company.pritomatic.rmc.dto;

import lombok.Data;

@Data
public class ChangePasswordRequest {

    private String usernameOrEmail;
    private String oldPassword;
    private String newPassword;
}
