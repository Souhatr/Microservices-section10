package com.souha.parfums;

import com.souha.parfums.entities.Parfum;
import com.souha.parfums.repos.ParfumRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;
@EnableFeignClients
@SpringBootApplication
public class ParfumMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParfumMicroserviceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(ParfumRepository parfumRepository) {
        return args -> {
            parfumRepository.save(Parfum.builder()
                    .NomParfum("sauvage")
                            .marqCode("DI")
                    .build());

        };
    }
   /* @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
*/
}
