package com.randhir.practice_lombok.controllers;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class WelcomeController {

    //Logger log = LoggerFactory.getLogger(WelcomeController.class);

    @GetMapping("/{username}")
    public String welcomeUser(@PathVariable String username){
        log.info(username);
        log.debug("Debug message , Honey");
        return "Welcome "+username;
    }
}
