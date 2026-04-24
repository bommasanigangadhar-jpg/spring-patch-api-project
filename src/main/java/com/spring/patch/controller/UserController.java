package com.spring.patch.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonpatch.JsonPatchOperation;
import com.spring.patch.converters.DefaultDomainToEntityConverter;
import com.spring.patch.converters.DefaultEntityToDomainConverter;
import com.spring.patch.domain.User;
import com.spring.patch.entity.UserEntity;
import com.spring.patch.service.UserService;
import com.spring.patch.util.JsonUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/api")
public class UserController {

    private final UserService userService;
    private final DefaultDomainToEntityConverter domainToEntityConverter;
    private final DefaultEntityToDomainConverter entityToDomainConverter;

    public UserController(UserService userService, DefaultDomainToEntityConverter domainToEntityConverter,
                          DefaultEntityToDomainConverter entityToDomainConverter){
        this.userService = userService;
        this.domainToEntityConverter = domainToEntityConverter;
        this.entityToDomainConverter = entityToDomainConverter;
    }

    @PostMapping(path = "/users", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> addUser(@RequestBody User user) {
        Long response = userService.addUser(domainToEntityConverter.convert(user));
        return ResponseEntity.ok("user created successfully with id: " + response);
    }

    @PatchMapping(path = "/users/{userid}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> patchUser(@PathVariable("userid") Long userId, @RequestBody List<JsonPatchOperation> patchOperations) {
        List<String> pathList = JsonUtil.extractPathsFromPatchOperations(patchOperations, new ObjectMapper());
        List<String> notAllowedFields = Arrays.asList("/id", "/createdAt", "/updatedAt");
        if (JsonUtil.isAnyMatch(pathList, notAllowedFields)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Some of provided field are not allowed to patch!");
        }
        Optional<UserEntity> userEntity = this.userService.getUserById(userId);
        UserEntity editEntity = this.userService.editUser(JsonUtil.patchEntity(userEntity.orElse(null), UserEntity.class, patchOperations));
        return ResponseEntity.ok(entityToDomainConverter.convert(editEntity));
    }

}
