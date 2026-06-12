package com.bichri.email;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("spring.mail")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EmailConfiguration {
    private String host;
    private String port;
    private String username;
    private String password;
}
