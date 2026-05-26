package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import lombok.NonNull;
import net.engineeringdigest.journalApp.enums.Sentiment;
import org.bson.types.ObjectId;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "journal_entries")// ye jo bracket mai likha hai uska matlab ki jo bhi name likha hai collection ka usse jake map ho jaega aur agar koi name nahi diya to class ka jo name hai usi ko dhundega
// Spring Data MongoDB ko batata hai ki ye class ek MongoDB collection ko represent karti hai.
@Data
public class journalentry {
// ye jo hamne class banayi hai use pojo class bhi bolte hai

    @Id
//    @NonNull  Jab nayi entry create hoti hai, id pehle null hoti hai   ye eroor de raha hai
    private ObjectId id ; // String hatake object id jo ki mongo db ki id ka datatype hai declare kara
    private String title ;
    private String content ;
    private LocalDateTime date ; // localdatetime ko ese use karte hai ya declare karke getter and setter banana padta hai
    //LocalDateTime class hoti hai, aur time us class ke object ka reference variable hota hai.
    //and jo classes hoti hai vo as a datatype use hoti hai
    private Sentiment sentiment ;

//    public LocalDateTime getDate() {
//        return date;
//    }

//    public void setDate(LocalDateTime date) {
//        this.date = date;
//    }
//
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public String getContent() {
//        return content;
//    }
//
//    public void setContent(String content) {
//        this.content = content;
//    }
}
