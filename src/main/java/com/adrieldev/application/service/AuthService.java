package com.adrieldev.application.service;

import com.adrieldev.web.dto.req.LoginRequest;
import com.adrieldev.web.dto.res.LoginResponse;

public interface AuthService {
    LoginResponse authenticate(LoginRequest request);
}
