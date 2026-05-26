package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface userrepo extends MongoRepository<User, ObjectId>//String>

{
    public User findByUsername(String username ) ; //Spring Data MongoDB me bhi method ka NAAM hi query hota hota
    //in short spring ab query apne aap hi bana leta hai also ye return karega us username ki puri entry ka object ka ref

    public User deleteByUsername(String username ) ; // pehla letter small hona chahiye kuch valid keywords hote hai jinke basis par method kam karte hai

}
