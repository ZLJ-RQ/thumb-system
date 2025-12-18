package com.wrs.thumbsystem.service;

import com.wrs.thumbsystem.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author 若倾
* @description 针对表【user】的数据库操作Service
* @createDate 2025-12-18 10:17:05
*/
public interface UserService extends IService<User> {
    User getLoginUser(HttpServletRequest request) ;

}
