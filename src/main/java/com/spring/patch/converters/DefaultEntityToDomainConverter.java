package com.spring.patch.converters;

import com.spring.patch.domain.User;
import com.spring.patch.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class DefaultEntityToDomainConverter implements Converter<UserEntity, User> {

    @Override
    public User convert(UserEntity input) {
        User user = new User();
        user.setUserName(input.getUserName());
        user.setFirstName(input.getFirstName());
        user.setLastName(input.getLastName());
        user.setPrimaryEmail(input.getPrimaryEmail());
        user.setSecondaryEmails(input.getSecondaryEmails());
        user.setGithubProfile(input.getGithubProfile());
        user.setLinkedinProfile(input.getLinkedinProfile());
        user.setTwitterProfile(input.getTwitterProfile());
        return user;
    }
}
