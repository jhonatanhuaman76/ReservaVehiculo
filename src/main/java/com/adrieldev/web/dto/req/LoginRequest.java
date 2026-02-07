package com.adrieldev.web.dto.req;

public record LoginRequest(
        String username,
        String password
) {
}
