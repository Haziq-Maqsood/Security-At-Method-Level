package com.hm.haziq.week6.SpringSecurity.SecuredApp.utills;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Permissions;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.security.Permission;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Permissions.*;
import static com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.Enums.Role.*;

public class PermissionMappings {

    private static final Map<Role, Set<Permissions>> map = Map.of(
            USER, Set.of(USER_VIEW, POST_VIEW),
            ADMIN, Set.of(POST_VIEW, POST_CREATE, POST_UPDATE, USER_VIEW, USER_CREATE, USER_DELETE)
    );

    public  static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role) {
        return map.get(role).stream()
                .map(permissions -> new SimpleGrantedAuthority(permissions.name()))
                .collect(Collectors.toSet());
    }

}
