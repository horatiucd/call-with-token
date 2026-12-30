package com.hcd.callwithtoken.service.greeting;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class GreetingController {

    @GetMapping("/greeting")
    Greeting greet() {
        return new Greeting("Hello from service!");
    }
}
