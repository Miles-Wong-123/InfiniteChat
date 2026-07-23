package io.github.mileswong123.infinitechat.authentication;

import io.github.mileswong123.infinitechat.authentication.model.User;
import io.github.mileswong123.infinitechat.authentication.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AuthenticationServiceApplicationTests {
    @Autowired
    private UserService userService;

    @Test
    void contextLoads() {
    }

    @Test
    void testUserService(){
        User user = userService.getById(1);
        System.out.println(user);
    }


}
