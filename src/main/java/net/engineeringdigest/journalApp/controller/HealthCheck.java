package net.engineeringdigest.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @GetMapping("/health-check")
    public String healthcheck(){
        return "ok";
    }
}

// yha pr restcontroller ekh special type ki hi component annotion hai jisse
// iss class ka spring bean i.e. object toh bnega hi sath hi yeah class  http methods ko
//handle bih krti hai  and jo bih isme endpoints hai aur url hai voh jo values return krte hai
// voh json ki form me hi krte hai and we map that url or end points to the health-check path .
//and get mapping ka mtlb hai ki yeah ekh get ki call hogi.

//postman is a type of software which is used to hit the rest api's.

//and requestMapping puri class pr mapping or path add kr deta hai
//and get , post , put and delete mapping se hum  sirf methods pr mapping or path add krte hai