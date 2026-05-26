package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "config_journal_app")
@Data
public class config_Entity {

    @Id
    private String id;   // ye Mongo ka _id hoga

    private String key;  // ye logical key hoga (weather_api)

    private String value;

}
