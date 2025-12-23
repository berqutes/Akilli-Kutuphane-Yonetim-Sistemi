package com.kutuphane.yonetim.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("📚 Akıllı Kütüphane Yönetim Sistemi API")
                        .version("1.0")
                        .description("Bu proje Spring Boot ile geliştirilmiştir. Tüm API uç noktaları aşağıdadır.")
                        .contact(new Contact()
                                .name("Proje Sahibi : Berat Berker Kaya") // Buraya Kendi Adını Yazabilirsin
                                .email("admin@mail.com")));
    }
}