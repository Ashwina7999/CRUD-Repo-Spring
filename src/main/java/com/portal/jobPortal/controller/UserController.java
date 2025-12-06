package com.portal.jobPortal.controller;

import com.portal.jobPortal.model.PortalResponse;
import com.portal.jobPortal.model.User;
import com.portal.jobPortal.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/login")
    public PortalResponse login(@RequestBody User user) {
        return service.loginVerification(user);
    }

    @PostMapping("/register")
    public PortalResponse register(@RequestBody User user) {
        return service.createUser(user);
    }
}
