package com.dreamteam.API.Rest.Backend.controller;

import com.dreamteam.API.Rest.Backend.model.UserModel;
import com.dreamteam.API.Rest.Backend.service.UserModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserModelController {

    private final UserModelService userService;

    @Autowired
    public UserModelController(UserModelService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserModel> getAllUsers() {
        return userService.getAllUsers();
    }
}
