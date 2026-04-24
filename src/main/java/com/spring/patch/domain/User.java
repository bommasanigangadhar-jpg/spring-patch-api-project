package com.spring.patch.domain;

import lombok.Data;

import java.util.List;

@Data
public class User {

    private String userName;
    private String firstName;
    private String lastName;
    private String primaryEmail;
    private List<String> secondaryEmails;
    private String githubProfile;
    private String linkedinProfile;
    private String twitterProfile;
}
