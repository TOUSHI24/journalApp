package net.engineeringdigest.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
//Ye Spring Boot me web/API controller hai.
//Jo bhi method return karega, wo directly client (browser/Postman) ko bhej diya jata hai (JSON/text).
//Basically ye @Controller + @ResponseBody ka combination hai.
@RestController
public class HealthCheck {

   // Ye HTTP GET request ke liye URL define karta hai.
   //GET request ka matlab: server se data lena.
   // url mai iska endpoint daloge to method chalegi
    @GetMapping("/health")
    public String healthcheck()
    {
        return "ok" ;
    }

// ek esa method banaya karo to pata chal jaega ki koi dikkat to nahi

}
