package io.github.mileswong123.infinitechat.authentication;

import io.github.mileswong123.infinitechat.authentication.controller.CommonController;
import io.github.mileswong123.infinitechat.authentication.controller.UserController;
import io.github.mileswong123.infinitechat.authentication.data.user.register.RegisterResponse;
import io.github.mileswong123.infinitechat.authentication.service.CommonService;
import io.github.mileswong123.infinitechat.authentication.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthenticationApiContractTests {
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() throws Exception {
        UserService userService = mock(UserService.class);
        CommonService commonService = mock(CommonService.class);
        UserController userController = new UserController();
        CommonController commonController = new CommonController();

        ReflectionTestUtils.setField(userController, "userService", userService);
        ReflectionTestUtils.setField(commonController, "commonService", commonService);
        when(userService.register(any())).thenReturn(new RegisterResponse().setPhone("13800138000"));

        mockMvc = MockMvcBuilders.standaloneSetup(userController, commonController).build();
    }

    @Test
    void registrationOnlyRequiresPhoneAndPassword() throws Exception {
        mockMvc.perform(post("/api/v1/user/register")
                        .contentType("application/json")
                        .content("{\"phone\":\"13800138000\",\"password\":\"123456\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void smsEndpointIsRemoved() throws Exception {
        mockMvc.perform(get("/api/v1/user/common/sms")
                        .param("phone", "13800138000"))
                .andExpect(status().isNotFound());
    }

    @Test
    void verificationCodeLoginEndpointIsRemoved() throws Exception {
        mockMvc.perform(post("/api/v1/user/loginCode")
                        .contentType("application/json")
                        .content("{\"phone\":\"13800138000\",\"code\":\"123456\"}"))
                .andExpect(status().isNotFound());
    }
}
