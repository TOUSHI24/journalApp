package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.entity.journalentry;
import net.engineeringdigest.journalApp.service.Userservice;
import net.engineeringdigest.journalApp.service.service;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

// after auth iske bad wala 4

@RestController
@RequestMapping("")
public class journalentrycontroller3u {

    @Autowired
    private service services ;// fields are usually declared as private for protection and method as public or protected si that can be used by other
    @Autowired
    private Userservice userservice;

    @PostMapping("{username}")
    public ResponseEntity<journalentry> createentryofuser(@RequestBody journalentry myentry , @PathVariable String username )
    {
        try {
            services.saveentry(myentry, username);
            return new ResponseEntity<>(myentry,HttpStatus.CREATED) ;
        }
        catch (Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ; // jo client behj raha hai vo valid nahi hai
        }
    }

//    @GetMapping
//
//    public List<journalentry> getall() {
//
//        return services.all()  ;
//
//    }

    @GetMapping("{username}") // isse us user ki sar entries aajaengi uski multiple entries hongi alag alag id ki
    public ResponseEntity<List<journalentry>> getalljournlentryofuser(@PathVariable String username) {
 // ResponseEntity<List<journalentry>> ye jab use karte hai jab sari entry ka object ka ref bhej na ha
 //   ResponseEntity<journalentry> ye jab use karte hai jab koi ek entry ka obj ka ref bhejna ho jese getby id
        User user = userservice.findbyusername(username) ;
        List<journalentry> je = user.getJournalentries() ;

        if (je!= null && !je.isEmpty())
        {
            return  new ResponseEntity<>(je, HttpStatus.OK) ;
        }
        return new ResponseEntity<>( HttpStatus.NOT_FOUND) ;
    }


    @GetMapping("id/{myid}") // isse ek particular id aaegi sari entries mai se
    public ResponseEntity<journalentry> getJournalEntryById(@PathVariable ObjectId myid) {

        Optional<journalentry> je = services.getbyid(myid);

        if (je.isPresent()) {
            return new ResponseEntity<>(je.get(), HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("id/{username}/{myid}")
    public ResponseEntity<?> deletejournalentry(@PathVariable  String username , @PathVariable ObjectId myid)
    {
        services.deletebyid(myid , username);
        return  new ResponseEntity<>(HttpStatus.NO_CONTENT) ;
    }

    @PutMapping("id/{username}/{myid}")
    public journalentry updatejournalentry(@PathVariable ObjectId myid ,  @RequestBody journalentry newentry , @PathVariable String username)
    {
        journalentry old = services.getbyid(myid).orElse(null);
        if(old != null){
            old.setTitle(newentry.getTitle() !=null && ! newentry.getTitle().equals("") ? newentry.getTitle() : old.getTitle());
            old.setContent(newentry.getContent() !=null && ! newentry.getContent().equals("") ? newentry.getContent() : old.getContent());
        }
        services.saveentry(old);
        return old ;
    }

}

