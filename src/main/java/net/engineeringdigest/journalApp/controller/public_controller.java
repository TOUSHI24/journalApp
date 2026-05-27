package net.engineeringdigest.journalApp.controller;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
import net.engineeringdigest.journalApp.service.Userservice;
import net.engineeringdigest.journalApp.utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Slf4j
public class public_controller {

    @Autowired
    Userservice userservice;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserDetailsServiceImpl userDetailsService;

    @Autowired
    JwtUtil jwtutil;

    @PostMapping("/signup")
    public void signup(@RequestBody User user)//“Is method me return nahi kiya gaya kyunki sirf save operation required tha; lekin real-world REST APIs me usually saved object ya status return karna better practice hoti hai.”
    {
        userservice.saveuser(user);
    }

    // Basic Auth → username/password Authorization tab me
    //JWT Auth → login credentials body me, token Authorization header me

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user)//“Is method me return nahi kiya gaya kyunki sirf save operation required tha; lekin real-world REST APIs me usually saved object ya status return karna better practice hoti hai.”
    {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));  // ye login credential check ho raha hai
            UserDetails userdetails = userDetailsService.loadUserByUsername(user.getUsername()); //Yaha UserDetails Spring Security ki ek interface hai ✅ Iska kaam hota hai authenticated user ka security data hold karna.Isme hota hai: username password roles/authorities account enabled hai ya nahi
            String jwt = jwtutil.generateToken(userdetails.getUsername());
//Jab user successfully login ho jata hai tab server ek token generate karta hai aur user ko de deta hai.  matlab ek particular time tak user login rahega

            return new ResponseEntity<>(jwt, HttpStatus.OK);
        } catch (Exception e) {
            log.error("exception occured while creating authentication token ", e);
            return new ResponseEntity<>("incorrect username or password ", HttpStatus.BAD_REQUEST);

        }
    }


    @GetMapping("/login-success")
    public ResponseEntity<String> loginSuccess(Authentication authentication) {

        OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

        String username = oauthUser.getAttribute("email"); // google wala

        if (username == null) {
            username = oauthUser.getAttribute("login"); // github wala
        }

        // check if user exists
        User userInDb = userservice.findbyusername(username);

        if (userInDb == null) {

            User newUser = new User();

            newUser.setUsername(username);

            // random password because github login has no password
            newUser.setPassword("oauth2user");

            userservice.saveuser(newUser);
        }

        String jwt = jwtutil.generateToken(username);

        return new ResponseEntity<>(jwt, HttpStatus.OK);
    }
}
//Authentication: User ki identity verify karne ka process hota hai, jaise username aur password check karke login karwana.
//Authorization: User ko kis resource ya feature ka access milega ye decide karne ka process hota hai, jaise ADMIN aur USER permissions.


//GitHub Login
//      ↓
//Spring Security authenticate
//      ↓
//login-success method
//      ↓
//Get GitHub user details
//      ↓
//Save in DB
//      ↓
//Generate JWT
//      ↓
//Return JWT
//Pehle
//username + password
//Ab
//GitHub authentication
//
//Lekin final result dono me:
//
//JWT token