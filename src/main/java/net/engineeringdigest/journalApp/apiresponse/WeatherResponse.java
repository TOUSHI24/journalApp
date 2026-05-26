package net.engineeringdigest.journalApp.apiresponse;

// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.ArrayList;
// ye class ek dto data transfer object hai jo json jo ki response mai aaega usko pojo mai convert karene ke liye hai fields match hnge aur chheze kam karengi

@Data
public class WeatherResponse {

    private Current current; // ye uska object declare kara hai resttempolate apne aap hi new object banaega

// ye jo json ko pojo mai convert kara hai par naming ki dikkatr aa sakti hai usme snake case use hota hai aur java pojo mai ideally camel case agar isme bhi snake use kar rahe ho to koi dikkat to nahi hai pr idustry mai esa nahi karte hai aur camel mai underscore bhi use nahi hota hai naming mai to @JsonProperty anno ka use karte hai ye batane ke liye ki ye vo property hai json ki

    @Data
    public class Current {
        @JsonProperty("observation_time")
        private String observationTime;
        private int temperature;

        @JsonProperty("weather_code")
        private int weatherCode;

        private ArrayList<String> weather_icons;
        private ArrayList<String> weather_descriptions;

        private int feelslike;

    }





}

