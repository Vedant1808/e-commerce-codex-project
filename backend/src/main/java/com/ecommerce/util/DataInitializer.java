package com.ecommerce.util;

import com.ecommerce.entity.*;
import com.ecommerce.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final RoleRepository roleRepository;
    public DataInitializer(RoleRepository roleRepository) { this.roleRepository = roleRepository; }

    @PostConstruct
    public void initRoles() {
        roleRepository.findByName(RoleType.USER).orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.USER).build()));
        roleRepository.findByName(RoleType.ADMIN).orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.ADMIN).build()));
    }
}
