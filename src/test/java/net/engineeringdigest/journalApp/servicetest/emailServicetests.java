
package net.engineeringdigest.journalApp.servicetest;
import net.engineeringdigest.journalApp.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class emailServicetests {

    @Autowired
    EmailService emailService ;

    @Test
    public void testss()
    {
        emailService.sendmail("0808ci231213.ies@ipsacademy.org","time pass", "ha ustad kya haal chal ");
    }
}
