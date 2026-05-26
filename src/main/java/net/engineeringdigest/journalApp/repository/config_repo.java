package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.entity.config_Entity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface config_repo extends MongoRepository<config_Entity, ObjectId>//String>


    // ye repo isiliye banayi hai taki ye mongo ko call kare
{

}
