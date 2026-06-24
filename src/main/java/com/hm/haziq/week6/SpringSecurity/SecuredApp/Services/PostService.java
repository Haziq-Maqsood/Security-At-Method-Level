package com.hm.haziq.week6.SpringSecurity.SecuredApp.Services;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.PostsDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.UserDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.PostsEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Exceptions.ResourceNotFoundException;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    public PostsDTO savePosts(PostsDTO postsDTO) {
        UserEntity userEntity = (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        postsDTO.setUser(modelMapper.map(userEntity, UserDTO.class));
        return modelMapper.map(postRepository.save(modelMapper.map(postsDTO, PostsEntity.class)), PostsDTO.class);
    }

    public List<PostsDTO> getAllPosts() {
        return postRepository
                .findAll()
                .stream()
                .map(postsEntity -> {
                    return modelMapper.map(postsEntity, PostsDTO.class);
                })
                .collect(Collectors.toList());
    }

    public PostsDTO getPostById(Long id) {
        UserEntity user = (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        log.info("Usser {}",user);
        return modelMapper.map(postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Post with id:"+id+" not found")), PostsDTO.class);
    }

    public PostsDTO updatePosts(Long id, PostsDTO postsDTO) {
        // 1. Get the existing entity (contains the DB values)
        PostsEntity existingEntity = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post with id:" + id + " not found"));

        // 2. Map DTO onto the EXISTING entity (only overwrites fields present in DTO)
//        modelMapper.map(postsDTO, existingEntity);

        // 3. Ensure the ID remains correct
        existingEntity.setId(id);
        existingEntity.setTitle(postsDTO.getTitle());
        existingEntity.setDescription(postsDTO.getDescription());

        // 4. Save the modified existing entity
        PostsEntity savedEntity = postRepository.save(existingEntity);

        return modelMapper.map(savedEntity, PostsDTO.class);
    }
}
