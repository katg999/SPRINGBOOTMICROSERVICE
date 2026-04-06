package com.appicenter.services.TutorialService;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TutorialServiceApplication {

    public static void main(String[] args){

        SpringApplication.run(TutorialServiceApplication.class, args);
        System.out.println("Inside Tutorilas Service");

    }
}
