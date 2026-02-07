package com.adrieldev.web.dto.res;

import java.util.List;

public record LoginResponse(
        String token,
        String username,
        List<String> roles,
        long expireAt
) {
}
