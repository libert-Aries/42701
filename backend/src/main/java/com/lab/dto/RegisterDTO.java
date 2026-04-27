package com.lab.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String username;
    private String password;
    private String confirmPassword;
    private String nickname;
    private String email;
    private String phone;
}
