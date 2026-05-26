package net.engineeringdigest.journalApp.servicetest;

import net.engineeringdigest.journalApp.repository.UserRepoImpl;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
@Disabled
public class userrepimpltests {

    @Autowired
   private  UserRepoImpl urimpl ;

    @Test
    public void tests()
    {
        urimpl.getuserforSA() ;
    }

}
