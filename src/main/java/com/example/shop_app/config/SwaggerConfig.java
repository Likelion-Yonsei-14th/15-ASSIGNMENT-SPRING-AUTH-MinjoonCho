package com.example.shop_app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI shopAppOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Shop App API")
                        .description("Shop App 상품 CRUD API 문서")
                        .version("v1.0.0"));
    }
}
