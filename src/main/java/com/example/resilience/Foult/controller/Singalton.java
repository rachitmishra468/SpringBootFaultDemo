package com.example.resilience.Foult.controller;


import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class Singalton {


    @Lookup
    public Prototype getPrototypeBeam(){
        return null;
    }

    public void doSomthing(){
        Prototype bean = getPrototypeBeam();
        bean.showMessage();
    }


}
