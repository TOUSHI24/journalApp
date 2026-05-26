package net.engineeringdigest.journalApp;// jo component scan hogan vo isi package ke andar hota hai
// unhi ka bean banega bean (Bean = object jiska control Spring ke paas hota hai)
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration; 
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.data.mongodb.core.convert.MongoDatabaseFactoryReferenceLoader;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;


@SpringBootApplication
@EnableAutoConfiguration
@EnableScheduling
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
	}

    @Bean//purpose Spring container me object (bean) create karna hota hai, purpose Spring container me object (bean) create karna hota hai,

    public RestTemplate restTemplate() {//RestTemplate = Java ka tool jo  kisi dusre server/API ko request bhejta hai  aur waha se response lekar aata hai
        return new RestTemplate(); // ese use karte hai bean banake fir jaha lagana ho kagao usually service layer mai hi use hota hai
    }
    @Bean // bean anno
    public PlatformTransactionManager add(MongoDatabaseFactory dbfactory){

        return new MongoTransactionManager(dbfactory);
//1️⃣ MongoDatabaseFactory → DB connection deta hai
//2️⃣ MongoTransactionManager → transaction handle karta hai


        }

}
