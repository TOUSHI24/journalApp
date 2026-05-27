//
//package net.engineeringdigest.journalApp.config;
//
//import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;

//ye old way hai

//@Configuration // iska matlab “Spring, ye ek configuration class hai — iska object tu khud bana jab app start ho ”
//@EnableWebSecurity
//public class SpringSecurity {
//
//    @Autowired
//    private UserDetailsServiceImpl userDetailsService;
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        return http.authorizeHttpRequests(request -> request
//                        .requestMatchers("/public/**").permitAll()
//                        .requestMatchers("/journal/**", "/user/**").authenticated()
//                        .requestMatchers("/admin/**").hasRole("ADMIN")
//                        .anyRequest().authenticated())
//                .httpBasic(Customizer.withDefaults())
//                .csrf(AbstractHttpConfigurer::disable)
//                .build();
//    }
//
//    @Autowired
//    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
//        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//}


package net.engineeringdigest.journalApp.config;

import net.engineeringdigest.journalApp.filter.JwtFilter;
import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SpringSecurity {

    private final UserDetailsServiceImpl userDetailsService;

    @Autowired
    JwtFilter jwtfilter ;

    // ✅ Constructor injection (best + no circular error)
    public SpringSecurity(UserDetailsServiceImpl userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // 🔐 Main Security Rules
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .authenticationProvider(authenticationProvider())   // 🔥 yaha authentication set hua
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/public/**").permitAll()
                        // OAuth2 endpoints allow karo
                        .requestMatchers(
                                "/oauth2/**",
                                "/login/**"
                        ).permitAll()
                        .requestMatchers("/journal/**", "/user/**").authenticated()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll() // ye isliye likha hai kyuki swagger ko spring sequrity block kardeti to inendpoint ko permit kiya
                        .anyRequest().authenticated())
//                .httpBasic(Customizer.withDefaults()) ye jwt lagane ke bad basic auth hataya
                // OAuth2 login enable
                .oauth2Login(oauth -> oauth
                        .defaultSuccessUrl("/public/login-success", true)// ye line batati hai ki user login successful ho jane ke bad is url pe bhejna
                )
                .csrf(AbstractHttpConfigurer::disable) // cross site request forgery  Attack me attacker tumhare browser ka use karke tumhari identity ke saath unwanted request bhej deta hai ye defaultly enable hota hai ise disable kar sakte hai
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED) // Session disable some app do mix basic auth with session management matlab har bar id pass dene par session create kar dega this is not ideal behaviour
                )// oauth 2 ke time stateless se hatake if req pe set kiua kyuki 1. OAuth request save  2. GitHub redirect  3. Callback pe request verifyYe temporarily session me save hota hai. Stateless mode me save hi nahi hota.
                .addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class)//Spring Security me already bohot filters hote hain. tum bol rahe ho  Mera JWT filter, UsernamePasswordAuthenticationFilter se pehle chalna chahiye.”
                // ese isliye kyuki traditioanlly ye usernam..... filter chalta hai par jwt mai username password ata hi nhi hai to kya karte hai ki jwt filter pehle laga dete hai to fir user validate ho jata hai aur upaf ki zarurat hi nhi padti
                .build();

    }
    //
    //    // 🔑 Ye OLD configureGlobal ka replacement hai
    @Bean
    public DaoAuthenticationProvider authenticationProvider() { //Ye old configureGlobal ka replacement hai ,  No circular dependency error ,  Fully Spring Boot 3+ friendly

        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);   // DB se user lane ke liye   ...  Is line ka actual meaning Tum Spring Security ko bol rahe ho:"Authentication ke time user lane ke liye ye UserDetailsService use karo"
        authProvider.setPasswordEncoder(passwordEncoder());      // password match karne ke liye

        return authProvider;

    }

    // 🔒 Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }//Agar tumhe AuthenticationManager ko apne code me use karna hai (especially JWT login API me), to uska bean banana padta hai.

}



//
//User request
//   ↓
//SecurityFilterChain
//   ↓
//DaoAuthenticationProvider   🔥
//        ↓
//UserDetailsServiceImpl  → DB se user
//   ↓
//PasswordEncoder → password check
//   ↓
//Access allow / deny


//Jab login hota hai tab flow
//
//Suppose user login karta hai:
//
//username = toushu
//password = 1234
//Step 1
//
//Spring Security internally call karta hai:
//
//loadUserByUsername("toushu")
//Step 2
//
//DB me user search hota hai
//
//User user = urepo.findByUsername(username);
//
//Yaha MongoDB/MySQL se user niklega.
//
//Step 3
//
//Agar user mil gaya
//
//if(user != null)
//
//to tum usko Spring Security wale UserDetails object me convert kar rahe ho.
//
//Ye sabse important part hai
//return org.springframework.security.core.userdetails.User.builder()
//
//Ye Spring Security ka ready-made builder hai.
//
//Tumhara normal DB user:
//
//{
// username: "toushu",
// password: "$2a$...",
// roles: ["USER"]
//}
//
//convert ho raha hai:
//
//UserDetails
//
//me.
//
//Ye fields set ho rahi hain
//Username
//.username(user.getUsername())
//Password
//.password(user.getPassword())
//
//⚠️ Ye encoded password hota hai DB wala.
//
//Example:
//
//$2a$10$asdadasdas...
//Roles
//.roles(user.getRoles().toArray(new String[0]))
//
//Agar DB me:
//
//["USER", "ADMIN"]
//
//hai to Spring Security internally bana dega:
//
//ROLE_USER
//ROLE_ADMIN
//Step 4
//.build();
//
//Ab final UserDetails object ready.
//
//Step 5
//
//Fir Spring Security:
//
//entered password
//VS
//DB encoded password
//
//compare karta hai using:
//
//PasswordEncoder
//Agar user nahi mila
//throw new UsernameNotFoundException(...)
//
//to login fail.