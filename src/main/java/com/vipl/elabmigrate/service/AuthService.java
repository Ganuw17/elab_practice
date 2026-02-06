package com.vipl.elabmigrate.service;

import com.vipl.elabmigrate.dto.LoginRequestDto;
import com.vipl.elabmigrate.dto.LoginResponseDto;

public interface AuthService {
	LoginResponseDto login(LoginRequestDto dto);
}
