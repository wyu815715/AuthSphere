package com.authsphere.authserver.service;


import com.authsphere.authserver.entity.Permission;
import com.authsphere.authserver.entity.Role;
import com.authsphere.authserver.entity.User;
import com.authsphere.authserver.repository.PermissionRepository;
import com.authsphere.authserver.repository.RoleRepository;
import com.authsphere.authserver.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final AuthCacheService cacheService;
    private final PermissionRepository permissionRepository;

    public RoleService(RoleRepository roleRepository, UserRepository userRepository, AuthCacheService cacheService, PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.cacheService = cacheService;
        this.permissionRepository = permissionRepository;
    }

    public void updateRolePermissions(String roleName, Set<String> permissions) {

        // 1.
        Role role = roleRepository.findByName(roleName)
                .orElseThrow();

        // 2.
        role.setPermissions(
                permissions.stream().map(p ->
                        permissionRepository.findByName(p)
                                .orElseGet(() -> {
                                    Permission newPermission = new Permission();
                                    newPermission.setName(p);
                                    return permissionRepository.save(newPermission);
                                })
                ).collect(Collectors.toSet())
        );

        roleRepository.save(role);

        // 🔥 3.
        List<User> users = userRepository.findByRoles_Name(roleName);

        // 🔥 4.
        for (User user : users) {
            cacheService.deleteAuthorities(user.getUsername());
        }
    }
}
