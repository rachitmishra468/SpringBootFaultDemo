package com.example.resilience.Foult.controller;


import com.example.resilience.Foult.model.Post;
import com.example.resilience.Foult.model.Product;
import com.example.resilience.Foult.service.ProductService;
import com.example.resilience.Foult.service.UserService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/api")

public class DemoController {

public final  Logger logger = LoggerFactory.getLogger(DemoController.class);
    UserService userService;

    public DemoController(UserService userService){
        this.userService =userService;
    }



    @PostMapping("/validate")
    @RateLimiter(name = "otpService", fallbackMethod = "otpFallback")
    public String validateOtp(@RequestParam String otp) {
        // Here you can implement your actual OTP verification logic
        logger.info("");
        logger.error("");
        logger.warn("");
        return "OTP " + otp + " is validated successfully!";
    }

    // Fallback method called when rate limit is exceeded
    public String otpFallback(String otp, Throwable t) {
        return "Too many OTP validation attempts. Please wait for 1 minute.";
    }

    @GetMapping("/user")
    public List<Post> getUSer(){
        return Arrays.asList(userService.getUsername());
    }

    @GetMapping("/post")
    public CompletableFuture<List<Post>> getUsers() throws InterruptedException {
        return userService.getPost()
                .thenApply(Arrays::asList); // convert Post[] -> List<Post>
    }

}
