package com.spring.patch.service;

import com.spring.patch.entity.UserEntity;

import java.util.Optional;

public interface UserService {

    Long addUser(UserEntity userEntity);
    Optional<UserEntity> getUserById(Long userId);
    UserEntity editUser(UserEntity userEntity);
}
