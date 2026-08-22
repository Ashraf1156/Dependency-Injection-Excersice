package com.example.sandwitchshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SandwitchShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(SandwitchShopApplication.class, args);

        SandwitchMaker sandwitchmaker = context.getBean(SandwitchMaker.class);

        System.out.println(sandwitchmaker.makeSandwitch());

        context.close();
    }

}
