package com.codewithgab.store;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // Saying that this class is the controller
public class HomeController {



    // The appName will have the name there is in the variable spring.application.name in the application.properties file
    // Shows the appName each time that we restart our website in the Run page
    @Value("${spring.application.name}")
    private String appName;



    @RequestMapping("/") // Root of our website
    public String index(){
        System.out.println("appName: " + appName);
        return "index.html";


    }




}
