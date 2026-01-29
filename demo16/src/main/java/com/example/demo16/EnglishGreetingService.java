package com.example.demo16;

import org.hibernate.mapping.GeneratorSettings;
import org.springframework.stereotype.Component;

@Component
public class EnglishGreetingService implements GreetingService {
    @Override
    public String getGreeting() {
        return "Hello Spring mvc";
    }
}
