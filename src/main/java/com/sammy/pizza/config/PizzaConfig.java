package com.sammy.pizza.config;

import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@ConfigurationProperties(prefix = "pizza")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
public class PizzaConfig {
    private String crust;
    private String sauce;
    private String topping;
}

