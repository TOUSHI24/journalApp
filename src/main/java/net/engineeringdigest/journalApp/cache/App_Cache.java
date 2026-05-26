package net.engineeringdigest.journalApp.cache;

import jakarta.annotation.PostConstruct;
import net.engineeringdigest.journalApp.entity.config_Entity;
import net.engineeringdigest.journalApp.repository.config_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class App_Cache {

    @Autowired
    config_repo configRepo ;

    public static Map<String ,String> appCache = new HashMap<>();

    @PostConstruct
    public void init() {
        List<config_Entity> all = configRepo.findAll();
        for (config_Entity configEntity : all) {

          appCache.put(configEntity.getKey(), configEntity.getValue()) ;

        }
    }
}
