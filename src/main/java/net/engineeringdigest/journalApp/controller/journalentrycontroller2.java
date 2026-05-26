package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.journalentry;
import net.engineeringdigest.journalApp.service.service;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// ye sabb controller hai jo services ko call karenge

@RestController //@RestController ek special annotation hai jo batata hai ki ye class RESTful web service banayegi.
// ye json ya xml return karta hai
@RequestMapping("/journalold")
// ye puri class pe mapping add kardega mapping matlba jab post mai mai likhoge to pehele end point journal fir slash lagake dusra endpoint
public class journalentrycontroller2 {
   //private Map<Long, journalentry> journalentries = new HashMap<>();

@Autowired
private service services ; // jo jisko call karta hai apan usko waha autowired matlab ki inject kar lete hai
//In summary, @RequestBody helps us handle incoming request data and map it to a new object each time, while @Autowired deals with pre-existing, managed beans.
//    @PostMapping
//    public journalentry createentry(@RequestBody journalentry myentry)//@RequestBody journalentry myentry → request body me jo JSON aayega usko journalentry object me map karega. {
//    {  myentry.setDate(LocalDateTime.now());
//        services.saveentry(myentry);
//        return myentry ;
//    }

    @GetMapping

    public List<journalentry> getall() {

        return services.all()  ;

    }

//    @GetMapping("id/{myid}")
//    public Optional<journalentry> getjournlentrybypathid(@PathVariable ObjectId myid) {
//
//        return Optional.ofNullable(services.getbyid(myid).orElse(null));
//    } response entity ka ex neeche isi getmaping ke sath

@GetMapping("id/{myid}")
    public ResponseEntity<journalentry> getjournlentrybypathid(@PathVariable ObjectId myid) { // ResponseEntity<?> iska matlab hai aur kisi bhi enty ka object return ho sakta hai

         Optional<journalentry> je = services.getbyid(myid) ;
         if (je.isPresent())
         {
             return  new ResponseEntity<>(je.get(), HttpStatus.OK) ;

         }
         return new ResponseEntity<>(je.get(), HttpStatus.NOT_FOUND) ;
   }



    @DeleteMapping("id/{myid}")
    public boolean deletejournalentry(@PathVariable ObjectId myid)
    {
        services.getbyid(myid) ;
        return  true ;
    }

//    @PutMapping("id/{id}")
//    public journalentry updatejournalentry(@PathVariable ObjectId id ,  @RequestBody journalentry newentry )
//    {
//        journalentry old = services.getbyid(id).orElse(null);
//        if(old != null){
//         old.setTitle(newentry.getTitle() !=null && ! newentry.getTitle().equals("") ? newentry.getTitle() : old.getTitle());
//            old.setContent(newentry.getContent() !=null && ! newentry.getContent().equals("") ? newentry.getContent() : old.getContent());
//        }
//        services.saveentry(newentry);
//        return newentry ;
//    }
//
}
