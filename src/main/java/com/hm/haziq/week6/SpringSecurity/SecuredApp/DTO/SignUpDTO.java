package com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO;


import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Permissions;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Role;
import lombok.Data;
import java.util.Set;

@Data
public class SignUpDTO {
    private String password;
    private String name;
    private String email;
    private Set<Role> roles;
    private Set<Permissions> permissions;
}
