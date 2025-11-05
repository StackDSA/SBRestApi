package com.stackdsa.restApi;

import org.springframework.web.bind.annotation.*;

@RestController
public class MyController {
    @GetMapping("/hello")
    public HelloResponse hello () {
        return new HelloResponse("Hello Bitch!");
    }

    @GetMapping("/hello/{name}")
    public HelloResponse helloVar (@PathVariable String name) {
        return new HelloResponse("Hi " + name + "!");
    }

    @PostMapping("/hello")
    public HelloResponse helloPost(@RequestBody String name) {
        return new HelloResponse("Hi " + name);
    }
}
