package com.example.sandwitchshop;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class SandwitchMaker {

    private final Bread bread;
    private final Sauce sauce;

    public SandwitchMaker(@Qualifier("multigrainbread") Bread bread,
                          @Qualifier("mayosauce") Sauce sauce){
        this.bread = bread;
        this.sauce = sauce;
    }

    public String makeSandwitch(){
        return "Making Sandwitch with " + bread.getBreadType()+ " and " + sauce.getSauceType();
    }
}
