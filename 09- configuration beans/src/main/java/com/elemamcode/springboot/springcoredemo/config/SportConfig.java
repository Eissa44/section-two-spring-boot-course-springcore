package com.elemamcode.springboot.springcoredemo.config;

import com.elemamcode.springboot.springcoredemo.common.Coach;
import com.elemamcode.springboot.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatics")
    public Coach swimCoach(){
        return new SwimCoach();
    }
}
