package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.userrepo;
import org.bson.types.ObjectId;
import org.slf4j.LoggerFactory; // logbck framework jo ki default use hota hai uska abstra ction hai ye]
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
//import java.util.logging.Logger;

@Component
@Slf4j
public class Userservice {

@Autowired
    private userrepo userrepos ;

 public void savee(User user)
    {
         userrepos.save(user) ;
    }


    private static final PasswordEncoder passwordencoder = new BCryptPasswordEncoder() ;


    // private static final Logger logger =  LoggerFactory.getLogger(Userservice.class); ye ek tarika hai par ham lombok ka slf4j ko use karenge iska ek anno bhi hai jisse ham use karenge to hame instance khud nahi create karna hoga  par uska jo object hai uska name hai log to log ke name se sare method chalenge

    public void saveuser(User user)
    {
        try{ user.setPassword(passwordencoder.encode(user.getPassword())); // ye getter and setter nina user entity ko autowired karke isliye likh pa raha hu kyuki mene method mai as a return type user entiy de rakhi hai pehli baat to pojo ko autowired karte hi nahi hai dusri vo pehle se hi as aN Object pass hoke aaraha hai controller se
        user.setRoles(Arrays.asList("USER"));
        userrepos.save(user) ;
        }

        catch (Exception e)
        {
            log.error("error occured for {} : " , user.getUsername() ,e   ); // Jab tum exception e ko last parameter me pass karte ho to logger uska full stack trace print kar deta hai.
            // {} ye paceholder hai o blank rehta hai isme bad mai value aajaegi isme abhi to name aaega user ka ye logeer mai is type se use hota hai


//            logger.warn("hahaha");
//            logger.info("hahaha");
//            logger.trace("hahaha");
//            logger.debug("hahaha");
        }
    }

    public void save_new_admin(User user)
    {
        user.setPassword(passwordencoder.encode(user.getPassword())); // ye getter and setter nina user entity ko autowired karke isliye likh pa raha hu kyuki mene method mai as a return type user entiy de rakhi hai pehli baat to pojo ko autowired karte hi nahi hai dusri vo pehle se hi as aN Object pass hoke aaraha hai controller se
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userrepos.save(user) ;
    }

    public void deletebyuser(String user)
    {
        userrepos.deleteByUsername(user) ;
    }


 public List<User> allusers()
 {
     return userrepos.findAll();
 }

 public Optional<User> getbyid(ObjectId id)
 {
     return userrepos.findById(id) ;
 }

 public  User findbyusername(String username)
 {
     return userrepos.findByUsername(username) ;
 }

 public void deletebyid(ObjectId id)
 {
     userrepos.deleteById(id);
 }

}
