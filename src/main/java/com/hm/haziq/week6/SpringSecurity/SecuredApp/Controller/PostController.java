package com.hm.haziq.week6.SpringSecurity.SecuredApp.Controller;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.PostsDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Services.PostService;
import jakarta.persistence.PrePersist;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostsDTO> savePosts(@RequestBody PostsDTO postsDTO) {
        return new ResponseEntity<>(postService.savePosts(postsDTO), HttpStatus.CREATED);
    }

    @GetMapping
    @Secured("POST_VIEW")
    public ResponseEntity<List<PostsDTO>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN') AND hasAnyAuthority('POST_VIEW','POST_UPDATE')")
    public ResponseEntity<PostsDTO> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PutMapping("/{id}")

    @PreAuthorize("@postSecurity.isOwnerOfPost(#id)")
    public ResponseEntity<PostsDTO> updatePosts(@RequestBody PostsDTO postsDTO, @PathVariable Long id) {
        return ResponseEntity.ok(postService.updatePosts(id,postsDTO));
    }

}
