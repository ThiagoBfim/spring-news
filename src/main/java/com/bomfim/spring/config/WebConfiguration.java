package com.bomfim.spring.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.accept.StandardApiVersionDeprecationHandler;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Good Article about it: https://www.danvega.dev/blog/spring-boot-4-api-versioning?ref=apisyouwonthate.com
 */
@Configuration
public class WebConfiguration implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        StandardApiVersionDeprecationHandler deprecationHandler = new StandardApiVersionDeprecationHandler();
        LocalDateTime deprecatedDate = LocalDateTime.of(2026, 5, 30, 0, 0);
        deprecationHandler.configureVersion("v1")
                .setDeprecationDate(ZonedDateTime.of(deprecatedDate, ZoneId.of("UTC")));
        configurer
                .useRequestHeader("x-version")
                .addSupportedVersions("v1", "v2")
                .setDeprecationHandler(deprecationHandler)
                .setDefaultVersion("v2");
    }

}
