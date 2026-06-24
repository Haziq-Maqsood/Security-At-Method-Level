package com.hm.haziq.week6.SpringSecurity.SecuredApp.Services;

import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.SignUpDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO.UserDTO;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities.UserEntity;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Exceptions.ResourceNotFoundException;
import com.hm.haziq.week6.SpringSecurity.SecuredApp.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new BadCredentialsException("User Not Found with Email:" + username));
    }

    public UserEntity getUserById(Long id){
        return  userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found with Id:" + id));
    }

    public UserDTO signup(SignUpDTO signUpDTO) {
        Optional<UserEntity> user = userRepository.findByEmail(signUpDTO.getEmail());
        if (user.isPresent()) {
            throw new BadCredentialsException("User Already Exists");
        }
        signUpDTO.setPassword(passwordEncoder.encode(signUpDTO.getPassword()));
        UserEntity saved = modelMapper.map(signUpDTO, UserEntity.class);
        return modelMapper.map(userRepository.save(saved), UserDTO.class);
    }


}
