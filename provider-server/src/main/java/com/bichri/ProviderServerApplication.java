package com.bichri;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.config.BootstrapMode;

import java.util.Random;

@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaRepositories(bootstrapMode = BootstrapMode.DEFERRED)
@EntityScan(basePackages = {"com.bichri", "dbviews"})
public class ProviderServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProviderServerApplication.class, args);
	}

//    @Bean
//    public Random random() {
//        return new Random();
//    }

}
