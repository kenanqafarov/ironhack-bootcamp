package com.SecurityTask.controller;

import com.SecurityTask.entity.Person;
import com.SecurityTask.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    
    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/hello")
    public String hello() {
        Person firstPerson = personRepository.findAll()
                .stream()
                .findFirst()
                .orElse(new Person("World"));
        return "Hello, " + firstPerson.getName() + "!";
    }
}
