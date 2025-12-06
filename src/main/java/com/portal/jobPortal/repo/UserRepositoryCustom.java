package com.portal.jobPortal.repo;

import com.portal.jobPortal.model.User;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryCustom {

    @Autowired
    private UserRepository repo;

    public User createUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public void updateUser(User user) {
        repo.save(user);
    }

    public void deleteUser(User user) {
        repo.delete(user);
    }

    public User checkForUserById(String userId) {
        return repo.findByUserid(userId);
    }

    public User checkForUserByEmailAndPassword(User user) {
        return repo.findByEmailAndPassword(user.getEmail(), user.getPassword());
    }
}
