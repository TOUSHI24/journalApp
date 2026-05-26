package net.engineeringdigest.journalApp.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "user" )//
// Spring Data MongoDB ko batata hai ki ye class ek MongoDB collection ko represent karti hai.
@Data // jab ham ye data anno lagate hai to constructor hat jata hai to hame no args and all args cons anno lagne padte hai taki error na aye cons call ho sake
@NoArgsConstructor
@AllArgsConstructor
@Builder // step by step object banane deta hai ja implementation ke time pe
public class User {
// ye jo hamne class banayi hai use pojo class bhi bolte hai

    @Id
    private ObjectId id;

    @Indexed(unique = true) // username ke pure column pe indexing hogi and har data unique hona chahiye
    @NonNull
    private String username;
    private String email ;
    private boolean sentimentanalysis ;

    @NonNull
    private String password;

    @DBRef // @DBRef ka use tab hota hai jab hum do alag collections ke beech relation banana chahte hain (jaise SQL mein foreign key hoti hai).
    private List<journalentry> journalentries = new ArrayList<>(); // new ArrayList<>(); ye object hota hai
    // ye ek ref ki tarah k   journalentries ye refrence
    // ye user jo hai ref rakhegi journalentry ka
    // ye jo pojo mai jo jo cheeze hai wahi jo iska structure hai wahi collection mai entry ka structure rehta hai

    private List<String> roles ;
}
