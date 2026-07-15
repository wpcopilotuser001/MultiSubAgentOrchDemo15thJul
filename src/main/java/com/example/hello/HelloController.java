package com.example.hello;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping(value = "/hello", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String hello() {
        return "Hello";
    }

    @GetMapping(value = "/good-morning", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String goodMorning() {
        return "Good Morning";
    }

    @GetMapping(value = "/good-bye", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    public String goodBye() {
        return "Good Bye";
    }
}
