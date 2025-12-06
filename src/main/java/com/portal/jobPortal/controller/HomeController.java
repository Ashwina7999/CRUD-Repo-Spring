package com.portal.jobPortal.controller;

import com.portal.jobPortal.model.PortalResponse;
import com.portal.jobPortal.model.User;
import com.portal.jobPortal.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(value = {"http://localhost:3000/", "https://ashwina7999.github.io"})
public class HomeController {

    @Autowired
    private UserService service;

    @GetMapping(value = {"/", "/home"})
    public PortalResponse getHomeDetails() {
        return service.getHomeDetails();
    }

    @PostMapping("/createUser")
    public PortalResponse addUser(@RequestBody User user) {
        return service.createUser(user);
    }

    @GetMapping("/viewAllUser")
    public PortalResponse getAllUser() {
        return service.getAllUsers();
    }

    @PutMapping("/updateUser")
    public PortalResponse updateUser(@RequestBody User user) {
        return service.updateUser(user);
    }

    @DeleteMapping("/deleteUser")
    public PortalResponse removeUser(@RequestBody User user) {
        return service.deleteUser(user);
    }

    @GetMapping("/checkUser")
    public PortalResponse checkUserExist(@RequestParam("userId") String userId) {
        return service.verifyUser(userId);
    }
}
