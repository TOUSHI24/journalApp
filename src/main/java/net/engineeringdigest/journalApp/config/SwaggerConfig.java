package net.engineeringdigest.journalApp.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Journal Application")
                        .description("ti is an api documentation")
                        .version("1.0")
                        .contact(new Contact()
                                .name("TOUSHI NIZAMI")
                                .email("toushinizami@gmail.com")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth")) // koi bhi name jese bearer auth name se ek security banayi hai jisse ya to sare endpoint permit ho jaenge ya to controller mai jake likhoge is name se sirf wahi honge
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }
}
//Kyuki login karne ke liye user ke paas already token nahi hota 😄

//Flow:
//
//User username/password bhejta hai
//Login successful
//JWT token milta hai
//Fir us token se secure APIs access karta hai

//❌ Agar @SecurityRequirement laga diya
//To Swagger bolega:
//“LoginAPI ko call karne ke liye bhi token chahiye”
//Jo logically galat hai 😂