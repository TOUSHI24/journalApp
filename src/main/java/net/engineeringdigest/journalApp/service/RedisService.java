package net.engineeringdigest.journalApp.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class RedisService {

    @Autowired
    private RedisTemplate redisTemplate ;


    public <T> T get(String key ,  Class<T> weatherResponseClass) // weather service se call aaega city and jis class mai convert karna hai vo dega fir isme check hoga ki redis cache mai hai kya
    {// jo class pass karenge wahi T ban jayegi aur wahi type ka object return hoga ishar T = weatherResponseclass hai mai <T> ke bad wla T ki baat kar raha hau

        try{// agar data hai to return karo

        Object o = redisTemplate.opsForValue().get(key) ; // ye jo rediska ops method hao object return karta jhai par apan ko pojo return kar wani hai to objevct mapper ka use karte hai
        // Redis se JSON data nikal rahe hain jo data redis mai store hota hai wo json for mat store hota hai

            if (o == null) {
                return null; // ✅ sabse important fix
            }

        ObjectMapper mapper = new ObjectMapper() ;
            // JSON aur Java object conversion ke liye object mapper ka use kar rahe hai jiska yahi kam hai
        return mapper.readValue(o.toString(),weatherResponseClass) ;
            // JSON ko POJO object me convert karke return kar rahe hain to string us json ko string mai convert karne ke loye fir jois class mai json ko convert katrna hai vo likhi jati hai
          }

        catch (Exception e)// nahi hai to nul return karo
        {
            log.error("exception", e );
            return null ;   // try cathch ka return type method pe depend karta hai agar method mai hai to try ath mai bhi hoga
        }

    }// ye get ka hai

    public void set(String key , Object o , Long ttl  ) {

        try {
            ObjectMapper om = new ObjectMapper() ;
            String jsonvalue = om.writeValueAsString(o);
            redisTemplate.opsForValue().set(key, jsonvalue, ttl, TimeUnit.SECONDS); // ye jo brackets mai likha hai ye set method ka syntax hai

        }

        catch (Exception e)
        {
            log.error("exception", e );
        }
    }


}
