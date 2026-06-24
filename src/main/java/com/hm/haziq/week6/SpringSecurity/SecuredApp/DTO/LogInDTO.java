package com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO;

import lombok.Data;

@Data
public class LogInDTO {
    private String email;
    private String password;
}
