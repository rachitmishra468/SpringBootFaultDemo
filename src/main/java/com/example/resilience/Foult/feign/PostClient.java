package com.example.resilience.Foult.feign;


import com.example.resilience.Foult.model.Post;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name ="postClient" , url ="https://jsonplaceholder.typicode.com")
public interface PostClient {
    @GetMapping("/posts")
    Post[] getPost();
}
