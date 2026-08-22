package com.example.sandwitchshop;

import org.springframework.stereotype.Component;

@Component("multigrainbread")
public class MultiGrainBread implements Bread{

    @Override
    public String getBreadType(){
        return "MultiGrainBread";
    }
}
