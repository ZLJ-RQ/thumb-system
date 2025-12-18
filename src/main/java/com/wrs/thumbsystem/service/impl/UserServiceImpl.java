package com.wrs.thumbsystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wrs.thumbsystem.constant.UserConstant;
import com.wrs.thumbsystem.mapper.UserMapper;
import com.wrs.thumbsystem.model.entity.User;
import com.wrs.thumbsystem.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

/**
* @author 若倾
* @description 针对表【user】的数据库操作Service实现
* @createDate 2025-12-18 10:17:05
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Override
    public User getLoginUser(HttpServletRequest request) {
        return (User) request.getSession().getAttribute(UserConstant.USER_LOGIN_STATE);
    }

}




