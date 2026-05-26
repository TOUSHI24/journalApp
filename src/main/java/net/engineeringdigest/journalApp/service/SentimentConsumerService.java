package net.engineeringdigest.journalApp.service;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import net.engineeringdigest.journalApp.entity.Sentimentdata;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;
import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
//import org.apache.kafka.common.serialization.StringDeserializer;

@Service
    public class SentimentConsumerService {

//        @Autowired
//        private EmailService emailService;
//
//        @KafkaListener(topics = "weekly-sentiments", groupId = "weekly-sentiment-group")
//        public void consume(Sentimentdata sentimentdata) {
//            sendEmail(sentimentdata);
//        }
//
//        private void sendEmail(Sentimentdata sentimentdata) {
//            emailService.sendmail(
//                    sentimentdata.getEmail(),
//                    "Sentiment for previous week",
//                    sentimentdata.getSentiment()
//            );
//        }
//    }
//
//
//



    public final class Consumer {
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
            properties.setProperty("ssl.truststore.password","zxcvbnm");
            properties.setProperty("key.deserializer", StringDeserializer.class.getName());
            properties.setProperty("value.deserializer", StringDeserializer.class.getName());
            properties.setProperty("group.id", "groupid");

            KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties);

            consumer.subscribe(Arrays.asList(TOPIC_NAME));

            while (true) {
                ConsumerRecords<String, String> messages = consumer.poll(Duration.ofMillis(100));

                messages.forEach(message -> {
                    System.out.println("Got message using SASL: " + message.value());
                });

            }
        }
    }}