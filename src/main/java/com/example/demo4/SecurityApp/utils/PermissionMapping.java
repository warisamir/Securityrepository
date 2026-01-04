package com.example.demo4.SecurityApp.utils;


import com.example.demo4.SecurityApp.entities.enums.Permission;
import com.example.demo4.SecurityApp.entities.enums.Roles;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.demo4.SecurityApp.entities.enums.Permission.*;
import static com.example.demo4.SecurityApp.entities.enums.Roles.*;

public class PermissionMapping {
    private static final Map<Roles, Set<Permission>>map= Map.of(
            USER,Set.of(USER_VIEW,POST_VIEW),
            CREATOR,Set.of(POST_CREATE,USER_UPDATE,POST_UPDATE),
            ADMIN, Set.of(USER_CREATE,POST_UPDATE,USER_UPDATE,POST_CREATE,USER_DELETE,POST_DELETE)
    );
    public static Set<SimpleGrantedAuthority> getAuthorities(Roles role){
        return map.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.name()))
                .collect(Collectors.toSet());
    }
}
