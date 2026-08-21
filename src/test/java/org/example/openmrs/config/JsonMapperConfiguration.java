package org.example.openmrs.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class JsonMapperConfiguration {

    @Bean
    @Qualifier("jsonMapper")
    public JsonMapper jsonMapper() {
        return new JsonMapper();
    }
}
