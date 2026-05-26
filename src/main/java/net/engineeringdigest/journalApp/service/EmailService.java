package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class EmailService {

    @Autowired
    JavaMailSender javaMailSender ; //JavaMailSender ek interface hai jo email send karne ke methods provide karta hai.  ye tabhi ata jab mail depency add karte ho to pura package aata hai to usme ye bhi hota hai

    public void sendmail(String to , String subject , String body )
    {
        try{
            SimpleMailMessage mail = new SimpleMailMessage(); // ye bhi usi dependency packahe ka hissa hai Ye email message ka object banati hai Isme to, subject, body set karte hain Fir JavaMailSender se send karte hain

            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);
            javaMailSender.send(mail);
        }

        catch (Exception e)
        {
            log.error("Exception while sendEmail", e) ;
        }

    }
}
