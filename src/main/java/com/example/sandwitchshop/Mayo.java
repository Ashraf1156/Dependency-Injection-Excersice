package com.example.sandwitchshop;

import org.springframework.stereotype.Component;

@Component("mayosauce")
public class Mayo implements Sauce{

    @Override
    public String getSauceType(){
        return "Mayo Sauce";
    }
}
