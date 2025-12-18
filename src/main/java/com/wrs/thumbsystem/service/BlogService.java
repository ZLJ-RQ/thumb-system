package com.wrs.thumbsystem.service;

import com.wrs.thumbsystem.model.entity.Blog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wrs.thumbsystem.model.vo.BlogVO;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author 若倾
* @description 针对表【blog】的数据库操作Service
* @createDate 2025-12-18 10:17:05
*/
public interface BlogService extends IService<Blog> {
    BlogVO getBlogVOById(long blogId, HttpServletRequest request);

}
