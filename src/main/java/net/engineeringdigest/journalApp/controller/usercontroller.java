package net.engineeringdigest.journalApp.controller;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/")  // 2 wala use kar rahe hai7
public class usercontroller {

    @Autowired Userservice userservice ;

    @GetMapping
    public List<User> getalll(){
        return userservice.allusers() ;
    }
//
//            @PostMapping
//            public void saveuser(@RequestBody User user)//“Is method me return nahi kiya gaya kyunki sirf save operation required tha; lekin real-world REST APIs me usually saved object ya status return karna better practice hoti hai.”
//            {
//                userservice.savenewuser(user);
//            }  ye yaha se hatake public controllr mai dal rahe hai

            @PutMapping("/{put}")
            public ResponseEntity<?> updateuser(@RequestBody User user, @PathVariable String put) // bina path variable diye agar hame put chalaenge to body mai username deke aur wahi pass deke sirf update password ka code ban jaega
            {// ye jo uppar likha hai iska matlab hai ki method ek http response return kareigi jo string wagera kuch bhi ho sakti hai
                // ye ? ka matkab hai wild card kuch bhi return kara sakte hai userentry ka object ya string jese "not found "
                User userindb = userservice.findbyusername(put) ;
                if (userindb != null) {
                    userindb.setUsername(user.getUsername()); // iska matlbah hai ki jo username abhi client bhej raha hai jo
                    // ki userentry jo ki pbject ka ref hai use get karenge to set ke andar hame username miljaega fir userindb jo
                    // hai jo ki ek local variable banaya hai jisme hamne old wali entry get kar rkhi hai usme set kardenge

                    userindb.setPassword(user.getPassword());
                    userservice.savee(userindb);
                }
                        return new ResponseEntity<>("User not found!", HttpStatus.NOT_FOUND);
    }

}