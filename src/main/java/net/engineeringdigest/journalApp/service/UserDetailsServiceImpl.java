package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

//Ye code MongoDB ke user ko Spring Security ke user me convert kar raha hai.

@Component
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private userrepo urepo ;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = urepo.findByUsername(username) ;
        if(user != null){
            return org.springframework.security.core.userdetails.User.builder() //UserDetails Spring Security ki ek interface hoti hai jo kisi bhi logged-in user ka security related pura data represent karti hai jaise username, password, roles aur account active hai ya nahi. Jab user login karta hai, Spring Security isi UserDetails object ki help se password check karta hai aur decide karta hai ki login allow karna hai ya nahi.  //  org.springframework.security.core.userdetails.User Spring Security ki ek ready-made class hai jo already UserDetails interface ko implement karti hai. Iska use hum apne database ke normal user ko Spring Security ke format me convert karne ke liye karte hain, taaki hume alag se UserDetails ki custom class na banani pade. Simple projects me ye class direct return karke authentication easily kar sakte hain.
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRoles().toArray(new String[0]))
                    .build();
        }
        throw new UsernameNotFoundException(" user not found with username : " + username ) ;
    }
}
//Ye class Spring Security ka core part hai.
//Iska kaam hota hai → database se user ko load karna authentication ke time.
//
//Jab koi login karta hai, Spring Security internally isi method ko call karta hai:
//
//loadUserByUsername(String username)
//
//Aur fir check karta hai:
//
//username exist karta hai ya nahi
//password sahi hai ya nahi
//user ke roles kya hain
//Ye class kya hai?
//public class UserDetailsServiceImpl implements UserDetailsService
//
//Yaha:
//
//UserDetailsService → Spring Security ki interface hai
//UserDetailsServiceImpl → tumhari custom implementation hai
//
//Matlab tum Spring Security ko bol rahe ho:
//
//"User kaha se lana hai aur kaise lana hai, vo mai bataunga."
//
//Flow samjho easy Hinglish me
//Step 1 — User login karta hai
//
//Example:
//
//username = toushu
//password = 12345
//Step 2 — Spring Security ye method call karta hai
//loadUserByUsername("toushu")
//Step 3 — Database me user search hota hai
//User user = urepo.findByUsername(username);
//
//Yaha urepo database se user nikal raha hai.
//
//Step 4 — Agar user mil gaya
//if(user != null)
//
//To tum database wale normal User object ko Spring Security ke format me convert kar rahe ho.
//
//Ye builder kya kar raha hai?
//return org.springframework.security.core.userdetails.User.builder()
//
//Ye Spring Security ka ready-made User object bana raha hai.
//
//Ye lines ka meaning
//Username
//.username(user.getUsername())
//
//Logged in user ka username set kar raha hai.
//
//Password
//.password(user.getPassword())
//
//Database wala encoded password de raha hai.
//
//Roles
//.roles(user.getRoles().toArray(new String[0]))
//
//User ke roles set kar raha hai.
//
//Example:
//
//["USER"]
//["ADMIN"]
//
//Spring Security baad me authorization ke liye use karta hai.
//
//Jaise:
//
//.hasRole("ADMIN")
//Build
//.build();
//
//Final UserDetails object create ho gaya.
//
//Agar user nahi mila
//throw new UsernameNotFoundException(...)
//
//To Spring Security login fail kar deta hai.
//
//Overall iska kaam ek line me
//
//Ye class:
//
//Database ke normal user ko Spring Security ke UserDetails object me convert karti hai taaki authentication ho sake.