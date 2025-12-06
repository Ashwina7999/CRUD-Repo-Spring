package com.portal.jobPortal.service;

import com.portal.jobPortal.model.Card;
import com.portal.jobPortal.model.PortalResponse;
import com.portal.jobPortal.model.User;
import com.portal.jobPortal.repo.UserRepositoryCustom;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
public class UserService {

    @Autowired
    private UserRepositoryCustom customRepo;

    public String generateUserId() {
        long randomNumber = ThreadLocalRandom.current()
                .nextLong(1_000_000_000L, 10_000_000_000L);
        return "U"+randomNumber;
    }

    public PortalResponse getHomeDetails() {

        PortalResponse response = PortalResponse.builder().build();
        Random random = new Random();

        try {
            List<User> users = customRepo.getAllUsers();
            Map<String, Long> genderCount = users.stream()
                    .collect(Collectors.groupingBy(User::getGender, Collectors.counting()));
            int men = genderCount.getOrDefault("Male", 0L).intValue();
            int women = genderCount.getOrDefault("Female", 0L).intValue();
            int total = men + women;
            int developer = IntStream.range(0, total).map(i -> random.nextBoolean() ? 1 : 0).sum();
            int tester = total-developer;
            int outcome = 100;
            List<Card> cards = new ArrayList<>();
            cards.add(new Card("employee", "Total", String.format("%02d", total)));
            cards.add(new Card("men", "Men", String.format("%02d", men)));
            cards.add(new Card("women", "Women", String.format("%02d", women)));
            cards.add(new Card("role", "Developer", String.format("%02d", developer)));
            cards.add(new Card("success", "Tester", String.format("%02d", tester)));
            cards.add(new Card("outcome", "Outcome", String.valueOf(outcome)));
            response.setCards(cards);
        } catch (Exception e) {
            System.out.println("Exception in getHomeDetails-"+ e.getMessage());
        }
        return response;
    }

    public PortalResponse createUser(User user) {
        PortalResponse response = PortalResponse.builder().build();

        try {
            String generatedUserID = generateUserId();
            user.setUserid(generatedUserID);
            user.setRole("User");
            User existing = customRepo.checkForUserByEmailAndPassword(user);
            if(!StringUtils.hasText(existing != null ? existing.getUserid() : null)) {
                User savedUser = customRepo.createUser(user);
                if(savedUser != null) {
                    response.setResponseMessage("user Added Successfully");
                } else {
                    throw new Exception();
                }
            }
            else {
                response.setResponseCode("Failure");
                response.setResponseMessage("User Already Exist. You are already a part of this organization");
            }
        } catch (Exception e) {
            System.out.println("Exception in getAllUser-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Failed to create user. Please try again later");
        }
        return response;
    }

    public PortalResponse getAllUsers() {
        PortalResponse response = PortalResponse.builder().build();

        try {
            List<User> users = customRepo.getAllUsers();
            if(!CollectionUtils.isEmpty(users)) {
                response.setUserList(users);
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception in getAllUser-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Failed to retrieve user. Please try again later");
        }
        return response;
    }

    public PortalResponse updateUser(User user) {
        PortalResponse response = PortalResponse.builder().build();

        try {
            User existing = customRepo.checkForUserByEmailAndPassword(user);
            if(existing != null) {
                user.setUserid(existing.getUserid());
                customRepo.updateUser(user);
                response.setResponseMessage("User Updated Successfully");
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception in verifyUser-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Failed To update the user. Please Try again later");
        }
        return response;
    }

    public PortalResponse deleteUser(User user) {
        PortalResponse response = PortalResponse.builder().build();

        try {
            User existing = customRepo.checkForUserByEmailAndPassword(user);
            if(existing != null) {
                customRepo.deleteUser(existing);
                response.setResponseMessage("User Deleted Successfully");
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception in removeUser-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Failed To Delete the User. Please enter valid username or password");
        }
        return response;
    }

    public PortalResponse verifyUser(String userId) {
        PortalResponse response = PortalResponse.builder().build();

        try {
            User user = customRepo.checkForUserById(userId);
            if(user != null) {
                response.setUserList(List.of(user));
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception in verifyUser-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Invalid user. Please Enter a valid User ID to proceed");
        }
        return response;
    }

    public PortalResponse loginVerification(User user) {
        PortalResponse response = PortalResponse.builder().build();

        try {
            User existing = customRepo.checkForUserByEmailAndPassword(user);
            if(existing != null) {
                response.setResponseCode("Success");
                response.setResponseMessage("Valid user");
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Exception in loginVerification-"+ e.getMessage());
            response.setResponseCode("Failure");
            response.setResponseMessage("Invalid user. Please Enter a valid credentials to proceed");
        }
        return response;
    }
}
