package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class Admin_controller {

    @Autowired
    Userservice userservice ;

    @GetMapping
    public ResponseEntity<List<User>> get_alluser() {

        List<User> allusers = userservice.allusers();

        if (allusers == null || allusers.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(allusers, HttpStatus.OK);
    }

    @PostMapping
    public  void addnew_admnin (@RequestBody User user)
    {
         userservice.save_new_admin(user) ;
    }


}
