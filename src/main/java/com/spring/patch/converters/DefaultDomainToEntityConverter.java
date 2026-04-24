package com.spring.patch.converters;

import com.spring.patch.domain.User;
import com.spring.patch.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DefaultDomainToEntityConverter implements Converter<User, UserEntity> {

    @Override
    public UserEntity convert(User input) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserName(input.getUserName());
        userEntity.setFirstName(input.getFirstName());
        userEntity.setLastName(input.getLastName());
        userEntity.setPrimaryEmail(input.getPrimaryEmail());
        userEntity.setSecondaryEmails(input.getSecondaryEmails());
        userEntity.setGithubProfile(input.getGithubProfile());
        userEntity.setLinkedinProfile(input.getLinkedinProfile());
        userEntity.setTwitterProfile(input.getTwitterProfile());
        return userEntity;
    }
}
