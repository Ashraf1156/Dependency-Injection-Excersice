package com.example.sandwitchshop;

import org.springframework.stereotype.Component;

@Component("mustardsauce")
public class Mustard implements Sauce{

    @Override
    public String getSauceType() {
        return "Mustard Sauce";
    }
}
