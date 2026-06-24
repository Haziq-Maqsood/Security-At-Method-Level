package com.hm.haziq.week6.SpringSecurity.SecuredApp.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostsDTO {

    private Long id;

    private String title;

    private String description;

    private UserDTO  user;

    private LocalDateTime createdDate;

    private LocalDateTime lastModified;

    private String createdBy;

    private String lastModifiedBy;


}
