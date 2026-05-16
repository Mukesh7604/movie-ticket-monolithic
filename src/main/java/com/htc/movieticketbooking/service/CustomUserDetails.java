package com.htc.movieticketbooking.service;
import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.entity.Users;
import com.htc.movieticketbooking.enums.Role;
import com.htc.movieticketbooking.repository.UserRepository;

@Service
public class CustomUserDetails implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetails(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
       
        Users user = userRepository.findByUserEmail(userEmail);
        if(user==null)
        {
        	throw new UsernameNotFoundException("User Not Found");
        }

  
        return new User(user.getUserEmail(), user.getUserPassword(),true,true,true,true, getAuthorities(user.getRole()));
    }

    private Collection<? extends GrantedAuthority> getAuthorities(Role role) {
        
    	
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }
}
