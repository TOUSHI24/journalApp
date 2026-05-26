package net.engineeringdigest.journalApp.scheduler;

//import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import net.engineeringdigest.journalApp.entity.Sentimentdata;
import net.engineeringdigest.journalApp.service.EmailService;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.entity.journalentry;
import net.engineeringdigest.journalApp.repository.UserRepoImpl;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import net.engineeringdigest.journalApp.enums.Sentiment;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;
//
//@Component
//public class userscheduler {
//
//    @Autowired
//    UserRepoImpl userRepoimpl ;
//
//    @Autowired
//    EmailService emailservice ;
//
//
//
//    @Autowired
//    KafkaTemplate<String , Sentimentdata > kafkaTemplate ;
//
////    @Autowired
////    SentimentAnalysisService sentimentAnalysisService ;
//
//    //@Scheduled(cron = "0 * * ? * *")
//    @Scheduled(fixedRate = 5000)
//    public void fetchusersandsendmail() // ye users fetch bhi karega and mail bhi bhejega
//    {
//
//        System.out.println("challu hai re baba mai ");
//
//        List<User> users = userRepoimpl.getuserforSA();
//        System.out.println(users.size());
//
//        for (User user : users) {
//
//            List<journalentry> journalEntries = user.getJournalentries();
//
//            List<Sentiment> sentiments = journalEntries.stream()
//                    .filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
//                    .map(x -> x.getSentiment())
//                    .collect(Collectors.toList());
//
//            Map<Sentiment, Integer> sentimentCounts = new HashMap<>();
//
//            for (Sentiment sentiment : sentiments) {
//                if (sentiment != null) {
//                    sentimentCounts.put(
//                            sentiment,
//                            sentimentCounts.getOrDefault(sentiment, 0) + 1
//                    );
//                }
//            }
//
//            Sentiment mostFrequentSentiment = null;
//            int maxCount = 0;
//
//            for (Map.Entry<Sentiment, Integer> entry : sentimentCounts.entrySet()) {
//                if (entry.getValue() > maxCount) {
//                    maxCount = entry.getValue();
//                    mostFrequentSentiment = entry.getKey();
//                }
//            }
//
//            if (mostFrequentSentiment != null) {
//
//                Sentimentdata sentimentData = Sentimentdata.builder()
//                        .email(user.getEmail())
//                        .sentiment("Sentiment for last 7 days " + mostFrequentSentiment)
//                        .build();
//
//                kafkaTemplate.send(
//                        "user_sentiment_1",
//                        sentimentData.getEmail(),
//                        sentimentData
//                );
//            }
//        }


//        List<User> users = userRepoimpl.getuserforSA();
//        for (User user:users)
//        {
//            List<journalentry> journalentries =user.getJournalentries() ;
//            List<String> filteredEntries = journalentries.stream()
//                    .filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
//                    .map(x -> x.getContent())
//                    .collect(Collectors.toList());
//            String entry = String.join(" ", filteredEntries);
//
//            String sentiment = sentimentAnalysisService.getsentiment(entry);
//
//            emailservice.sendmail(
//                    user.getEmail(),
//                    "Sentiment for last 7 days" ,
//                    sentiment
//            );
//            }
//        }






//        package your.project;

import java.util.Properties;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public final class userscheduler {
    public static void main(String[] args) {

        String TOPIC_NAME = "user_sentiment_1";
        String TRUSTSTORE_PASSWORD = "zxcvbnm";

        String jaasTemplate = "org.apache.kafka.common.security.scram.ScramLoginModule required username=\"%s\" password=\"%s\";";
        String jaasConfig = String.format(jaasTemplate, "avnadmin", "AVNS_dey_BbRR3IVeXU5goLW");

        Properties properties = new Properties();
        properties.setProperty("bootstrap.servers", "kafka-33f484c9-toushinizami-535b.c.aivencloud.com:25000");
        properties.setProperty("security.protocol", "SASL_SSL");
        properties.setProperty("sasl.mechanism", "SCRAM-SHA-256");
        properties.setProperty("sasl.jaas.config", jaasConfig);
        properties.setProperty("ssl.endpoint.identification.algorithm", "");
        properties.setProperty("ssl.truststore.type", "jks");
        properties.setProperty("ssl.truststore.location", "C:\\kafka\\client.truststore.jks");
        properties.setProperty("ssl.truststore.password", TRUSTSTORE_PASSWORD);
        properties.setProperty("key.serializer", StringSerializer.class.getName());
        properties.setProperty("value.serializer", StringSerializer.class.getName());

        KafkaProducer<String, String> producer = new KafkaProducer<>(properties);

        for (int i = 0; i < 10; i++) {
            String message = "Hello from Java using SASL " + (i + 1) + "!";

            producer.send(new ProducerRecord<>(TOPIC_NAME, message), (metadata, exception) -> {
                if (exception == null) {
                    System.out.println("✅ Message sent successfully to topic: " + metadata.topic());
                } else {
                    System.out.println("❌ Error while sending message");
                    exception.printStackTrace();
                }
            });

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }

        producer.close();
    }
}