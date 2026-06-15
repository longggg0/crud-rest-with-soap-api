package com.example.task02.config;

import com.example.task02.config.properties.AppProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private AppProperties appProperties;
    @Bean
    public RestClient restClient(){

        return RestClient.builder()
                .baseUrl(appProperties.getBaseUrl())
                .build();

    }

}
