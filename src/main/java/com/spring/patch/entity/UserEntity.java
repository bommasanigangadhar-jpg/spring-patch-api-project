package com.spring.patch.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="user_registration")
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", nullable = false, unique = true)
    private String userName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "primary_email", nullable = false, unique = true)
    private String primaryEmail;

    @ElementCollection
    @CollectionTable(
            name = "user_secondary_emails",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "email")
    private List<String> secondaryEmails;

    @Column(name = "github_profile")
    private String githubProfile;

    @Column(name = "linkedin_profile")
    private String linkedinProfile;

    @Column(name = "twitter_profile")
    private String twitterProfile;

}
