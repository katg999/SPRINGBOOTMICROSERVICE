package com.appicenter.services.TutorialService;


import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/tutorials")
public class TutorialController {



    @GetMapping("/users")
    public String  getUsers() {

        String usersUrl = "http://localhost:8080/users";


        RestTemplate restTemplate = new RestTemplate();
        String users = restTemplate.getForObject(usersUrl, String.class);

        return "The users are :"+users;




    }
}
