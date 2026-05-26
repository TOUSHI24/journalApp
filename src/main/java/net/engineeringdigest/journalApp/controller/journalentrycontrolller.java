package net.engineeringdigest.journalApp.controller;//🔹 REST API kya hoti hai?
//
//        REST = Representational State Transfer
//        API = Application Programming Interface
//
//        👉 REST API ek rule-based system hota hai jisse ek software dusre software se baat karta hai using HTTP protocol.
//
//        Example:
//
//        Frontend (React / Android app)
//
//        Backend (Spring Boot / Node.js)
//        Frontend REST API ke through backend se data mangta / bhejta hai.
//
//        🔹 REST API kaise kaam karti hai?
//
//        REST API URLs (endpoints) + HTTP methods use karti hai.
//
//        Example:package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.journalentry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

    @RestController
    @RequestMapping("/_journal")
    // ye puri class pe mapping add kardega mapping matlab end point se map
    public class journalentrycontrolller {
       // ye without dtabase ke liye
        private Map<Long, journalentry> journalentries = new HashMap<>();
       //Map<KeyType, ValueType> map = new HashMap<>();

        @GetMapping  // ("/abc")
        // chaho to esa likh sakte ho do end point create ho jaenge par abhi ham
        // do maping use kar rahe hai ek get and  post agar postman par get karoge to to get wali method call hogi agr pst karoge to post wali

        public List<journalentry> getall() {
// ye jo methods hote hai rest controller class ke andar unhe public hona zaruri hai kyuki
// unhe external http req access ya invoke kar sake

            return  new ArrayList<>(journalentries.values());
        }

        @PostMapping
        public boolean createentry(@RequestBody journalentry myentry) {
         //  journalentries.put(myentry.getId(), myentry);
            return true;
        }

        @GetMapping("id/{myid}")
        public journalentry getjournlentrybypathid(@PathVariable Long myid) {
            return  journalentries.get(myid);
        }


//@RequestBody journalentry myentry
//@RequestBody → iska matlab hai:
//Tumhare request me jo JSON data bheja gaya hai, wo automatically journalentry object me convert ho jayega.
//Example: tum Postman me bhejte ho:
//{
//  "id": 1,
//  "title": "First Journal",
//  "content": "Hello World"
//}
//to Spring Boot automatically karega:
//journalentry myentry = new journalentry();
//myentry.setId(1);
//myentry.setTitle("First Journal");
//myentry.setContent("Hello World");
//— ye setter methods internally call honge.
//Step 3 — journalentries.put(myentry.getId(), myentry);
//Tumhare paas ek Map hai:
//private Map<Long, journalentry> journalentries = new HashMap<>();
//Map ka structure hota hai:
//key → value
//.put(key, value) → Map me ek entry store karta hai.
//Yaha:
//myentry.getId() → tumhare object ka id value deta hai (example: 1)
//myentry → poora object store ho jayega


        @DeleteMapping("id/{myid}")
        public journalentry deletejournalentry(@PathVariable Long myid)
        {
            return null ;//journalentries.remove(myid) ;
        }

        @PutMapping("id/{id}")
        public journalentry updatejournalentry(@PathVariable Long id,  @RequestBody journalentry myentry )
        {
            return null ; // journalentries.put(id , myentry) ;
        }
    }
