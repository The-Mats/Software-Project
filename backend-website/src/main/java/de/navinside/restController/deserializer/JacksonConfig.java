package de.navinside.restController.deserializer;

import com.fasterxml.jackson.databind.module.SimpleModule;
import de.navinside.restController.pojo.JobWrapper;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer customDeserializer() {
        return jacksonObjectMapperBuilder ->
                jacksonObjectMapperBuilder.deserializerByType(JobWrapper.class, new JobWrapperDeserializer());

    }

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer customSerializer() {
        return jacksonObjectMapperBuilder -> {
                jacksonObjectMapperBuilder.serializerByType(JobWrapper.class, new JobWrapperSerializer());
            };
    }

}



