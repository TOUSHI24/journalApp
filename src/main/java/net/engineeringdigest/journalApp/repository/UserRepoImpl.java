package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

// sabse pehle to ham ye sab normal repo mai bhi likh sakte the name se hi query ban jati par isiliye nahi likh rahe kyuki jab bohot sare rules ya criteria aa jae run time pe hi choose karna ho to tab mongodb and spring boot mai mongo template jo ki bean hai autowire kar sakte hai aur criteria class and query class ka USE KARTE HAI
// my sql mai inki jagah alg classes use hoti hai 

@Component
public class UserRepoImpl {

    @Autowired
    private MongoTemplate mongotemplate ;  //MongoTemplate is a low-level Spring Data class that provides direct control over MongoDB operations, allowing developers to create custom queries, aggregations, and complex database interactions.

    public List<User> getuserforSA() {

        Query query = new Query() ;

        // ye jo .addCriteria() method hai ye spring data mongo db ka ek normal mehtod hai


        //query.addCriteria(Criteria.where("email").exists(true)) ;
        //query.addCriteria(Criteria.where("email").ne(null).ne(""));
        // ye jo uppar likha hai iski jagah email check karne ke liye email ka regular expression bhi likh sakte hai vo jyada behtar rahega

        query.addCriteria(Criteria.where("email").regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") );
        query.addCriteria(Criteria.where("sentimentanalysis").is(true)) ;

        // ye jo uppar 3 query likhi hai ye ad mai hai matlab ye rule ya criteria fulfil ho uske bad ye bhi uske bad ye bhi
        // ek hota hai or jiska matlab  ya to ye hojaye ya to ye ya to  ye

        Criteria criteria = new Criteria() ; //usually ese object bante hai par jo uppar . where use kiya hai vo bina object banye ho jata hai class ke name se kyuki wo criteria class ka static mehtod hai

        // ye or wala hai par iski koi zarurat nahi hai abhi
        // query.addCriteria(criteria.orOperator(Criteria.where("username").is("sec"),Criteria.where("sentimentanalysis") )) ;

        List<User> users = mongotemplate.find(query, User.class);
        return users ;


    }
}

