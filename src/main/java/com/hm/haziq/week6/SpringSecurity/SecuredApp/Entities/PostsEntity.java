package com.hm.haziq.week6.SpringSecurity.SecuredApp.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Auditable;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Table(name = "Posts")
//@EntityListeners(AuditingEntityListener.class)//this will enable the auditing for this entity
public class PostsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    @ManyToOne
    private UserEntity user;


    //you can add your custom logics here using these
    @PrePersist
    void beforeSave() {
        System.out.println("Before save method");
    }
    @PreUpdate
    void beforeUpdate() {
        System.out.println("Before update method");
    }
    @PreRemove
    void beforeRemove() {
        System.out.println("Before remove method");
    }
}
