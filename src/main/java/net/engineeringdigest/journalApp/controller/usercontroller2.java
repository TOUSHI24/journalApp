package net.engineeringdigest.journalApp.controller;
import net.engineeringdigest.journalApp.apiresponse.WeatherResponse;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.Userservice;
import net.engineeringdigest.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class usercontroller2  {

    @Autowired Userservice userservice ;
    @Autowired
    WeatherService weatherService ;

//    @GetMapping
//    public List<User> getalll(){
//
//        return userservice.all() ;   ye apan admin mai banaenge
//    }

    @PutMapping
    public ResponseEntity<?> updateuser(@RequestBody User user) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication(); // security context holder ek box hai jisme login details entries sab kuch us user ka hoga get context se uski credentials ka object ban jaega get authentication se use ki details nikal jati hai
        String username = auth.getName(); // basic auth wala user

        User userindb = userservice.findbyusername(username); // local variable mai us username se pura user save kardete hai

        if (userindb == null) {
            return new ResponseEntity<>("User not found!", HttpStatus.NOT_FOUND);
        }

        userindb.setUsername(user.getUsername()); // ye jo req body matlba postman ki body se jo dnge wo set kar rahe hai
        userindb.setPassword(user.getPassword());

        userservice.saveuser(userindb);

        return new ResponseEntity<>("User updated successfully", HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<?>deleteuser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        userservice.deletebyuser(auth.getName());

        return new ResponseEntity<>("deleted user", HttpStatus.OK) ;
    }

    @GetMapping
    public ResponseEntity<?> greetings() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication(); // auth ke andar user ajata hai short mai batau to

        WeatherResponse weatherResponse = weatherService.getweather("Mumbai") ;

        String greeting ="" ;
        if (weatherResponse != null)
        {
            greeting ="weather feels like " + weatherResponse ;
        }


        return new ResponseEntity<>("hello " + auth.getName() + greeting , HttpStatus.OK);
        }

}

