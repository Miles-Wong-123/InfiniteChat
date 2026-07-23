package io.github.mileswong123.infinitechat.authentication.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Snowflake;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.mileswong123.infinitechat.authentication.constants.user.ErrorEnum;
import io.github.mileswong123.infinitechat.authentication.data.user.login.LoginRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.login.LoginResponse;
import io.github.mileswong123.infinitechat.authentication.data.user.register.RegisterRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.register.RegisterResponse;
import io.github.mileswong123.infinitechat.authentication.data.user.updateAvatar.UpdateAvatarRequest;
import io.github.mileswong123.infinitechat.authentication.data.user.updateAvatar.UpdateAvatarResponse;
import io.github.mileswong123.infinitechat.authentication.exception.DatabaseException;
import io.github.mileswong123.infinitechat.authentication.exception.UserException;
import io.github.mileswong123.infinitechat.authentication.model.User;
import io.github.mileswong123.infinitechat.authentication.mapper.UserMapper;
import io.github.mileswong123.infinitechat.authentication.service.UserService;
import io.github.mileswong123.infinitechat.authentication.utils.JwtUtil;
import io.github.mileswong123.infinitechat.authentication.utils.NickNameGeneratorUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.IdUtil;
import org.springframework.util.DigestUtils;

import javax.annotation.Resource;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Resource
    private JwtUtil jwtUtil;

    @Override
    public RegisterResponse register(RegisterRequest request) {
        String phone = request.getPhone();
        String password = request.getPassword();

        if (isRegister(phone)){
            throw new UserException(ErrorEnum.REGISTER_ERROR);
        }

        Snowflake snowflake = IdUtil.getSnowflake(1, 1);
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());

        User user = new User()
                .setUserId(snowflake.nextId())
                .setPassword(encryptedPassword)
                .setPhone(phone)
                .setUserName(NickNameGeneratorUtil.generateNickName());

        boolean isUserSave = this.save(user);
        if (!isUserSave){
            throw new DatabaseException("数据库异常，保存用户信息失败");
        }

        return new RegisterResponse().setPhone(phone);
    }

    private boolean isRegister(String phone){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);

        long count = this.count(queryWrapper);

        return count > 0;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", request.getPhone());

        User user = this.getOnly(queryWrapper, true);
        String password = DigestUtils.md5DigestAsHex(request.getPassword().getBytes());
        if (user == null || !password.equals(user.getPassword())){
            throw new UserException(ErrorEnum.LOGIN_ERROR);
        }

        LoginResponse response = new LoginResponse();
        BeanUtils.copyProperties(user, response);
        String token = jwtUtil.generate(String.valueOf(user.getUserId()));
        response.setToken(token);
        return response;
    }

    @Override
    public UpdateAvatarResponse updateAvatar(String id, UpdateAvatarRequest request) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", Long.valueOf(id));
        User user = this.getOnly(queryWrapper, true);
        if (user == null) {
            throw new UserException(ErrorEnum.NO_USER_ERROR);
        }

        user.setAvatar(request.avatarUrl);
        boolean isUpdate = this.updateById(user);
        if (!isUpdate) {
            throw new DatabaseException(ErrorEnum.UPDATE_AVATAR_ERROR);
        }

        UpdateAvatarResponse response = new UpdateAvatarResponse();
        BeanUtil.copyProperties(user, response);

        return response;
    }
}




