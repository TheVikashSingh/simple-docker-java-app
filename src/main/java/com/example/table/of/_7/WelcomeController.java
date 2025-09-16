package com.example.table.of._7;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {


    @GetMapping("")
    public String tableof1337(){
        StringBuilder stringBuilder = new StringBuilder("");

        for(int i=1; i<11; i++){
            stringBuilder.append("1337 x " + i + " = " + (1337*i)).append("||");
        }

        return String.valueOf(stringBuilder);
    }

}
