package com.vipl.elabmigrate.security;

import com.vipl.elabmigrate.entity.UserMaster;
import com.vipl.elabmigrate.repository.UserMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserMasterRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserMaster user = userRepo.findByTusername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new User(
                user.getTusername(),
                user.getTpwd(),
                Collections.singleton(
                        new SimpleGrantedAuthority("ROLE_" + user.getRole().getRolename())
                )
        );
    }
}
