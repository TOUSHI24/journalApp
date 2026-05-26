
// redis online server bhi nahi hai aur online data base bhi nahi hai ye laptop ki ram mai hi store karta hai aur usi mai server run karta hai
// par redis cloud bhi hota hai
package net.engineeringdigest.journalApp.servicetest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class Redistests {

    @Autowired
    private RedisTemplate redisTemplate ; //RedisTemplate = Spring Boot ka tool jo Redis me data save, read, update aur delete karne ke liye ready-made methods deta hai.

@Test
public void testsendmail()
{


redisTemplate.opsForValue().set("email","toushinizami@gmail.com") ; // redis temp
Object salary = redisTemplate.opsForValue().get("salary"); // isme jo object likha hai Object ka matlab hai koi bhi type ka data store kar sakte ho.Java me har class indirectly Object class se inherit karti hai.
int a = 1 ;
}
}
