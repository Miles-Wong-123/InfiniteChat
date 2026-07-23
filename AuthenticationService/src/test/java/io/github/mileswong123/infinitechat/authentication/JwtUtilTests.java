package io.github.mileswong123.infinitechat.authentication;

import io.github.mileswong123.infinitechat.authentication.utils.JwtUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtUtilTests {
    @Test
    void generatedTokenCanBeParsedOnCurrentJavaRuntime() {
        JwtUtil jwtUtil = new JwtUtil("test-only-jwt-secret-with-sufficient-length-1234567890");

        String token = jwtUtil.generate("42");

        assertEquals("42", jwtUtil.parse(token).getSubject());
    }
}
