package com.qphi.app.model.requestResponse;

import lombok.Data;

@Data
public class LoginUserDto {
    private String email;
    private String password;
}
