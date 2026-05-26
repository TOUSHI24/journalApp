package net.engineeringdigest.journalApp.service;
//Controller = request leta hai
//        Service = logic lagata hai
//        Repository = database se baat karta hai
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.entity.journalentry;
import net.engineeringdigest.journalApp.repository.repo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// yaha ham logic likhenge jo entry create karega database mai
@Component
public class service {

@Autowired
    private repo repos ;
@Autowired
    private Userservice userservice ;

@Transactional
 public void saveentry(journalentry je , String usernam ) // my entry ki jagah name badal diya je kar diya
 //  ye jo my entry likha hai use yaha chnage bhi karsakte ho agar dono jagah alag name ho to bhi java mai koi dikkat nahi hai object ke
 {
     je.setDate(LocalDateTime.now());
     User user = userservice.findbyusername(usernam);
     journalentry saved = repos.save(je) ;
     user.getJournalentries().add(saved) ;
     userservice.savee(user);// us username se jo aayi puri entity
 }

    public void saveentry(journalentry je  )
    {
        repos.save(je) ;
    }

 public List<journalentry> all() // isse ek list ke andar entries ka object inject ho jata hai
 {
     return repos.findAll();
 }

 public Optional<journalentry> getbyid(ObjectId id)
 {
     return repos.findById(id) ;
 }  // particular id ki puri entry ka object ka ref return karegi

 public void deletebyid(ObjectId id , String username)
 {
  User user =   userservice.findbyusername(username);
  user.getJournalentries().removeIf(x -> x.getId().equals(id)) ;
  userservice.savee(user);
  repos.deleteById(id);
 }
}
