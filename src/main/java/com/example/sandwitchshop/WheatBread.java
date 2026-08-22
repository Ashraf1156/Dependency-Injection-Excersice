package com.example.sandwitchshop;

import org.springframework.stereotype.Component;

@Component("wheatbread")
public class WheatBread implements Bread{

    @Override
    public String getBreadType(){
        return "WheatBread";
    }
}
