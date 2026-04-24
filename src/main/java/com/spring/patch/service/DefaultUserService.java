package com.spring.patch.service;

import com.spring.patch.converters.DefaultEntityToDomainConverter;
import com.spring.patch.entity.UserEntity;
import com.spring.patch.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DefaultUserService implements UserService {

    private final UserRepository userRepository;
    private final DefaultEntityToDomainConverter entityToDomainConverter;

    public DefaultUserService(UserRepository userRepository, DefaultEntityToDomainConverter entityToDomainConverter) {
        this.userRepository = userRepository;
        this.entityToDomainConverter = entityToDomainConverter;
    }

    @Override
    public Long addUser(UserEntity userEntity) {
        UserEntity userEntityOutput = userRepository.save(userEntity);
        return userEntity.getId();
    }

    @Override
    public Optional<UserEntity> getUserById(Long userId) {
        return this.userRepository.findById(userId);
    }

    @Override
    public UserEntity editUser(UserEntity userEntity) {
        return userRepository.saveAndFlush(userEntity);
    }
}
