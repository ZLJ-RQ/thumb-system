package com.wrs.thumbsystem.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wrs.thumbsystem.mapper.BlogMapper;
import com.wrs.thumbsystem.model.entity.Thumb;
import com.wrs.thumbsystem.model.entity.User;
import com.wrs.thumbsystem.model.vo.BlogVO;
import com.wrs.thumbsystem.service.BlogService;
import com.wrs.thumbsystem.model.entity.Blog;
import com.wrs.thumbsystem.service.ThumbService;
import com.wrs.thumbsystem.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
* @author 若倾
* @description 针对表【blog】的数据库操作Service实现
* @createDate 2025-12-18 10:17:05
*/
@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog>
    implements BlogService {

    @Resource
    private UserService userService;

    @Resource
    @Lazy
    private ThumbService thumbService;

    @Override
    public BlogVO getBlogVOById(long blogId, HttpServletRequest request) {
        Blog blog = this.getById(blogId);
        User loginUser = userService.getLoginUser(request);
        return this.getBlogVO(blog, loginUser);
    }

    private BlogVO getBlogVO(Blog blog, User loginUser) {
        BlogVO blogVO = new BlogVO();
        BeanUtil.copyProperties(blog, blogVO);
        //访客访问blog 直接返回blog
        if (loginUser == null) {
            return blogVO;
        }
        //用户登录 查询点赞状态
        Thumb thumb = thumbService.lambdaQuery()
                .eq(Thumb::getUserId, loginUser.getId())
                .eq(Thumb::getBlogId, blog.getId())
                .one();
        blogVO.setHasThumb(thumb != null);

        return blogVO;
    }

}




