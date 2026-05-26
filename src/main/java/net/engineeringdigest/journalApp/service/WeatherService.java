package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.apiresponse.WeatherResponse;
import net.engineeringdigest.journalApp.cache.App_Cache;
import net.engineeringdigest.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

//@Component
@Service // ye bhi component jesa hi hai bean hi banata hai par pata chal jata hai agar koi aur code dekhke to ye service layer hai
public class WeatherService {

    @Value("${weather.api.key}")
    private   String apikey ; //  = "5e4b9d624ea36b432341281073092dcd";  value anno lagake ese ref dene ke aur static final hatana padega kyuki ab cheeze class level pe nahi hai

    //private static final String APi = "";

    @Autowired
    private RestTemplate resttemplate;

    @Autowired
    private App_Cache appCache ;

    @Autowired
    private RedisService redisService ;

    public WeatherResponse getweather(String city) {

       //   String finalapi = APi.replace("CITY", city).replace("apikey", apikey);

        WeatherResponse weatherResponse = redisService.get(city, WeatherResponse.class);// yaha ham koi si bhi class de sakte hai kyuki redisservice mai jo ethod hai vo generc return type ka hai
        if(weatherResponse != null)
        {
            return weatherResponse ;
        }
        else {

            System.out.println("Full Cache: " + App_Cache.appCache);
            String finalapi = App_Cache.appCache.get("api").replace("<city>", city).replace("<apikey>", apikey);
            ResponseEntity<WeatherResponse> response = resttemplate.exchange(finalapi, HttpMethod.GET, null, WeatherResponse.class);  // ye jo WeatherResponse.class  likha hai isme ham json ko pojo mai convert kar rahe hai isko deserilization bolte hai aur iska ulta serialization
            WeatherResponse body = response.getBody(); // httpmethod.GET jo likha dikh raha hai uppar ye api ke uppar get ki call hai

            if (body != null)
            {
                redisService.set( city , body , 300l) ;
            }
            return body ;
        }
// Redis cache se data check kar rahe hain aur JSON ko WeatherResponse POJO me convert kar rahe hain


        // isko else mai daldiya
//        System.out.println("Full Cache: " + App_Cache.appCache);
//        String finalapi = App_Cache.appCache.get("api").replace("<city>", city).replace("<apikey>", apikey);
//        ResponseEntity<WeatherResponse> response = resttemplate.exchange(finalapi, HttpMethod.GET, null, WeatherResponse.class);  // ye jo WeatherResponse.class  likha hai isme ham json ko pojo mai convert kar rahe hai isko deserilization bolte hai aur iska ulta serialization
//        WeatherResponse body = response.getBody(); // httpmethod.GET jo likha dikh raha hai uppar ye api ke uppar get ki call hai
//        return body.toString();
        // toString() ek method hai jo object ko String me convert karta hai ya to metod ko Weatherresponse ka return type likho ya use tostring use karo
        // .class jo likha hai waha us jagah pe sirf wahi clss ka name likha hai jisme  tum json  convert karna chate ho







    // ab ham post req kese bhejte hai vo dekhenge par ye sirf ek example hai is api mai post api ka kuch kam hi nahi hai

       // String finalap = APi.replace("CITY", city).replace("apikey", apikey);
        // agar kuch post karna hai to request entity mai http entity bhejni padti hai ye ek response container hota hai jisme hota hai response body(data) and headers (extra info)

     //   HttpHeaders httpHeaders = new HttpHeaders() ;
      //  httpHeaders.set("key","value") ;

     //   User user = User.builder().username("sec").password("sec").build() ;  // ye builder ek tarika hai step by step object nanane ka iske liye jis class ka bana rahe ho uspe lombok ka anno @ Builder laga hona chahiye je yaha entiy ka bana rahe hia to uspe matlab User class mai laga hai

      //  HttpEntity<User> httpEntity = new HttpEntity<>(user , httpHeaders) ;

       // ResponseEntity<WeatherResponse> respons = resttemplate.exchange(finalap, HttpMethod.POST, null, WeatherResponse.class);
     //   WeatherResponse body = respons.getBody();
      //  return body.toString();

    }

}
