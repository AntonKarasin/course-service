package ru.be.prog.platform.course.service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000") // Разрешенный источник
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowCredentials(true) // Разрешить отправку куков
                .allowedHeaders("*")
//                .exposedHeaders("Authorization") // Если нужно вернуть кастомные заголовки
                .maxAge(3600); // Время кеширования предварительных запросов
    }
}
