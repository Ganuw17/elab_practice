package com.vipl.elabmigrate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vipl.elabmigrate.dto.LoginRequestDto;
import com.vipl.elabmigrate.dto.LoginResponseDto;
import com.vipl.elabmigrate.entity.UserMaster;
import com.vipl.elabmigrate.exception.InvalidCredentialsException;
import com.vipl.elabmigrate.repository.UserMasterRepository;
import com.vipl.elabmigrate.security.JwtTokenProvider;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserMasterRepository userRepo;

    @Autowired
    private JwtTokenProvider jwtProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

        UserMaster user = userRepo.findByTusername(dto.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("User not found"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getTpwd())) {
            throw new InvalidCredentialsException("Incorrect password");
        }

        String token = jwtProvider.generateToken(user.getTusername());

        return new LoginResponseDto(
                token,
                user.getTusername(),
                user.getRole().getRolename()
        );
    }
}
