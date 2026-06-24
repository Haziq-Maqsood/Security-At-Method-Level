package com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Permissions;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Role;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.utills.PermissionMappings;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.Permission;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String email;
    private String password;
    private String name;
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Permissions> permissions;


    //assign using class
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        Set<SimpleGrantedAuthority>  authorities = new HashSet<>();
//        roles.forEach(role -> {
//            Set<SimpleGrantedAuthority> permissions = PermissionMappings.getAuthoritiesForRole(role);
//            authorities.addAll(permissions);
    //        authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
//        });
//        return authorities;
//        //for this comment the enum permissions
//    }

    //saving to database
    @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            Set<SimpleGrantedAuthority> authorities = roles.stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name()))
                    .collect(Collectors.toSet());

            permissions.forEach(
                    permission -> authorities.add(new SimpleGrantedAuthority(permission.name()))
            );
            return authorities;
        }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
