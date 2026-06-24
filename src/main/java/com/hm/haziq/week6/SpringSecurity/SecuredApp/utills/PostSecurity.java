package com.hm.haziq.week6.SpringSecurity.SecuredApp.utills;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.PostsDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurity {

    private final PostService postService;

    public boolean isOwnerOfPost(Long id){
        UserEntity user =  (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostsDTO postsDTO = postService.getPostById(id);
        return postsDTO.getUser().getId().equals(user.getId());
    }
}
