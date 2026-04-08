package com.appicenter.services.TutorialService;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/tutorials")
public class TutorialController {

    @GetMapping("/users/{userId}")
    public User getUsers(@PathVariable Integer userId) {

        String usersUrl = "http://localhost:8080/users/" + userId;


        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(usersUrl, User.class);






    }
}
