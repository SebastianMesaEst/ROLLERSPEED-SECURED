package com.rollerspeed.service;

import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rollerspeed.repository.UserRepository;
import com.rollerspeed.security.UserEntity;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {
    private final UserRepository repo;
    public DatabaseUserDetailsService(UserRepository repo){this.repo=repo;}
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity u = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: "+username));
        var authorities = u.getRoles().stream()
                .map(r-> new SimpleGrantedAuthority(r.getName()))
                .collect(Collectors.toSet());
        return new org.springframework.security.core.userdetails.User(u.getUsername(), u.getPassword(), authorities);
    }
}