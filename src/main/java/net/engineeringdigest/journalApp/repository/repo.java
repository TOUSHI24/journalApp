package net.engineeringdigest.journalApp.repository;
//ORM (Object Relational Mapping)
//👉 Java objects ko database tables se map karne ka concept.
//Matlab: class ↔ table, object ↔ row
//Example tools: Hibernate, EclipseLink
//JPA (Java Persistence API)
//👉 ORM ko implement karne ke rules/standard.
//        Matlab: JPA ek specification hai, actual kaam ORM tools (jaise Hibernate) karte hain.
//

import net.engineeringdigest.journalApp.entity.journalentry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
// ye repo mainly database se communicate karne ke liye banate hai
// likhne ko to kuch bhi likh saktye hai par best practice kya hai  ye controller -> service -> repositry ko

public interface repo extends MongoRepository<journalentry, ObjectId>//String>
 //   isme component ki zarurat nahi padti ese hi bean bana ke rakh leta hai

// ye ek interface hai jo apan ne dependency add kari thi mongodb ki usi mai aaega and isme kuch methods hote hai
    // jo apan use kar sakte hai and isme <> iske andar entity class k name(jispe uppar kam karne wale hai )
        // and id ka type dala hai
{
}
