package net.engineeringdigest.journalApp.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.entity.journalentry;
import net.engineeringdigest.journalApp.service.Userservice;
import net.engineeringdigest.journalApp.service.service;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// after auth iske bad wala hai ye

@RestController
@RequestMapping("/journal")
public class jcontroller_4 {

    @Autowired
    private service services;
    @Autowired
    private Userservice userservice;

    @SecurityRequirement(name = "bearerAuth")
    @PostMapping
    public ResponseEntity<journalentry> createentryofuser(@RequestBody journalentry myentry) {

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName();
            services.saveentry(myentry, username);
            return new ResponseEntity<>(myentry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // jo client behj raha hai vo valid nahi hai
        }
    }

//    @GetMapping
//
//    public List<journalentry> getall() {
//
//        return services.all()  ;
//
//    }

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping
    public ResponseEntity<List<journalentry>> getalljournlentryofuser() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userservice.findbyusername(username);
        List<journalentry> je = user.getJournalentries();

        if (je != null && !je.isEmpty()) {
            return new ResponseEntity<>(je, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("id/{myid}")
    public ResponseEntity<journalentry> getJournalEntryById(@PathVariable ObjectId myid) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userservice.findbyusername(username);
        List<journalentry> collect = user.getJournalentries().stream().filter(x -> x.getId().equals(myid)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<journalentry> je = services.getbyid(myid);
            if (je.isPresent()) {
                return new ResponseEntity<>(je.get(), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @SecurityRequirement(name = "bearerAuth")
    @DeleteMapping("id/{myid}")
    public ResponseEntity<?> deletejournalentry(@PathVariable ObjectId myid) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        services.deletebyid(myid, username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("id/{myid}")
    public ResponseEntity<?> updatejournalentry(@PathVariable ObjectId myid, @RequestBody journalentry newentry) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userservice.findbyusername(username);
        List<journalentry> collect = user.getJournalentries().stream().filter(x -> x.getId().equals(myid)).collect(Collectors.toList());


        if (!collect.isEmpty()) {
            Optional<journalentry> je = services.getbyid(myid);
            if (je.isPresent()) {
                journalentry old = je.get();
                old.setTitle(newentry.getTitle() != null && !newentry.getTitle().equals("") ? newentry.getTitle() : old.getTitle());
                old.setContent(newentry.getContent() != null && !newentry.getContent().equals("") ? newentry.getContent() : old.getContent());
                services.saveentry(old);
                return new ResponseEntity<>(old, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}

