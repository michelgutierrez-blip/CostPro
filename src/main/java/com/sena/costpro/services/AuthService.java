package com.sena.costpro.services;

import com.sena.costpro.dtos.auth.LoginRequestDto;
import com.sena.costpro.dtos.auth.LoginResponseDto;

public interface AuthService {
    
    LoginResponseDto login(LoginRequestDto dto);

}
