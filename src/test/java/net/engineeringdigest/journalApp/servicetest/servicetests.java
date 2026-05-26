package net.engineeringdigest.journalApp.servicetest;


import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.userrepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest // iske bina jo bean bana rakhi hai vo create nahi hogi jo bhi autowired karoge wo null hi dikhaega
@Disabled
public class servicetests {

    @Autowired
  public userrepo userrepos ;

     // isse test band hoajata hai
    @Test
    public void find_by_username()
    {
//        assertEquals(4 , 4); // ese bohot sare mehtods hote hai
   //  Assertions.assertNotNull(userrepos.findByUsername("same")); // asserion dot lagake fir esa likhke bhi likh sakte hai and dusra tareeka jo uppar likha hai par usme recommendations nahi aate haif
       User user = userrepos.findByUsername("same") ;
        Assertions.assertTrue(!user.getJournalentries().isEmpty());
    }

    @ParameterizedTest // parameterized methods ke liye
    @CsvSource ({  // comma seprated values  ise data dete hai  ese hi value  source and enum source method bhi hota hai

            "1,2,3" ,
            "1,2,4"
    })
    public void test( int a , int b , int expected ){
        Assertions.assertEquals(expected , a+b );
    }

}

// .\mvn test  agar mvn hai to nahi to .\mvnw test se bhi sare test chala sakte ho terminal pe se and
// test coverage check kar sakte hai java test coverage plug in add karke and usme run by coivergqae karke