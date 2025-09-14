package com.example.resilience.Foult.controller;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Prototype {

    public void showMessage(){
        System.out.println("Prototype Bean instance: " + this);
    }
}
