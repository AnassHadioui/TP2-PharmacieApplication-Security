package com.pharmacy.service;

import com.pharmacy.entity.Role;
import com.pharmacy.entity.User;
import com.pharmacy.repository.RoleRepository;
import com.pharmacy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.HashSet;

@Service
public class InitData {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        // Create roles if they don't exist
        if (roleRepository.count() == 0) {
            Role adminRole = new Role("ADMIN");
            Role pharmacienRole = new Role("PHARMACIEN");
            Role caissierRole = new Role("CAISSIER");
            Role clientRole = new Role("CLIENT");

            roleRepository.saveAll(Arrays.asList(adminRole, pharmacienRole, caissierRole, clientRole));
            System.out.println("=== ROLES CREATED ===");
        }

        // Create admin user if doesn't exist
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setRoles(new HashSet<>(Arrays.asList(roleRepository.findByName("ADMIN"))));
            userRepository.save(admin);
            System.out.println("=== ADMIN USER CREATED ===");
        }

        // Create pharmacien user if doesn't exist
        if (!userRepository.existsByUsername("pharma")) {
            User pharmacien = new User();
            pharmacien.setUsername("pharma");
            pharmacien.setPassword(passwordEncoder.encode("pharma123"));
            pharmacien.setEnabled(true);
            pharmacien.setRoles(new HashSet<>(Arrays.asList(roleRepository.findByName("PHARMACIEN"))));
            userRepository.save(pharmacien);
            System.out.println("=== PHARMACIEN USER CREATED ===");
        }

        // Create caissier user if doesn't exist
        if (!userRepository.existsByUsername("caisse")) {
            User caissier = new User();
            caissier.setUsername("caisse");
            caissier.setPassword(passwordEncoder.encode("caisse123"));
            caissier.setEnabled(true);
            caissier.setRoles(new HashSet<>(Arrays.asList(roleRepository.findByName("CAISSIER"))));
            userRepository.save(caissier);
            System.out.println("=== CAISSIER USER CREATED ===");
        }

        // Create client user if doesn't exist
        if (!userRepository.existsByUsername("client")) {
            User client = new User();
            client.setUsername("client");
            client.setPassword(passwordEncoder.encode("client123"));
            client.setEnabled(true);
            client.setRoles(new HashSet<>(Arrays.asList(roleRepository.findByName("CLIENT"))));
            userRepository.save(client);
            System.out.println("=== CLIENT USER CREATED ===");
        }
    }
}