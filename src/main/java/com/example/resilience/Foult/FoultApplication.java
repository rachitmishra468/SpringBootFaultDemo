package com.example.resilience.Foult;

import com.example.resilience.Foult.controller.Singalton;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class FoultApplication implements CommandLineRunner {


	@Autowired
	Singalton singalton;
	public static void main(String[] args) {
		SpringApplication.run(FoultApplication.class, args);
	}


	@Override
	public void run(String ... args)throws Exception{
		singalton.doSomthing();
		singalton.doSomthing();
	}

}
