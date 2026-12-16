package com.example;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration 
@ComponentScan 
public class AppConfig {
    @Bean
    @Primary
    public orderService getOrder(){
        return new orderService();
    }

    @Bean 
    public orderService getOrder2(){
        return new orderService();
    }
}
