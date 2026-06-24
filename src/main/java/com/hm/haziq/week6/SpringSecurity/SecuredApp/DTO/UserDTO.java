package com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO;


import lombok.Data;

@Data
public class UserDTO {
    private String name;
    private String email;
    private Long id;
}
