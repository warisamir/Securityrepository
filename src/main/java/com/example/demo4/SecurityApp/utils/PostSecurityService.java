package com.example.demo4.SecurityApp.utils;

import com.example.demo4.SecurityApp.dto.PostDTO;
import com.example.demo4.SecurityApp.entities.PostEntity;
import com.example.demo4.SecurityApp.entities.User;
import com.example.demo4.SecurityApp.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurityService {
    private final PostService postService;
    boolean isOwnerOfPost(Long postId){
        User user=(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostDTO postdto=postService.getPostById(postId);
        return postdto.getAuthor().getId().equals(user.getId());
    }
}
