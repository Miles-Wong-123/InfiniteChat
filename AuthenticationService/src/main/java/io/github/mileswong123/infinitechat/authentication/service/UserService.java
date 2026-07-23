package io.github.mileswong123.infinitechat.authentication.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.github.mileswong123.infinitechat.authentication.data.user.login.LoginRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.login.LoginResponse;
import io.github.mileswong123.infinitechat.authentication.data.user.register.RegisterRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.register.RegisterResponse;
import io.github.mileswong123.infinitechat.authentication.data.user.updateAvatar.UpdateAvatarRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.updateAvatar.UpdateAvatarResponse;
import io.github.mileswong123.infinitechat.authentication.model.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    default User getOnly(QueryWrapper<User> wrapper, boolean throwEx){
        wrapper.last("limit 1");

        return this.getOne(wrapper, throwEx);
    }

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    UpdateAvatarResponse updateAvatar(String id, UpdateAvatarRequest request);
}
