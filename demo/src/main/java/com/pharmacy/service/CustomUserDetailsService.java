package com.pharmacy.service;

import com.pharmacy.entity.User;
import com.pharmacy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("=== LOADING USER: " + username + " ===");

        User user = userRepository.findByUsername(username);
        if (user == null) {
            System.out.println("=== USER NOT FOUND: " + username + " ===");
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        System.out.println("=== USER FOUND: " + user.getUsername() + " ===");
        System.out.println("=== USER ROLES: " + user.getRoles() + " ===");

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true, true, true,
                getAuthorities(user.getRoles())
        );
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Collection<com.pharmacy.entity.Role> roles) {
        System.out.println("=== CONVERTING ROLES TO AUTHORITIES ===");
        return roles.stream()
                .map(role -> {
                    String authority = "ROLE_" + role.getName();
                    System.out.println("=== ROLE: " + role.getName() + " -> AUTHORITY: " + authority + " ===");
                    return new SimpleGrantedAuthority(authority);
                })
                .collect(Collectors.toList());
    }
}