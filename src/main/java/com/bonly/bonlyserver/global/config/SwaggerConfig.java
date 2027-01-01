package com.bonly.bonlyserver.global.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        Info info = new Info()
                .title("B-Only")
                .description("B-Only(비온리) 백엔드 API 명세입니다")
                .version("0.0.1");

        return new OpenAPI()
                .info(info)
                .addServersItem(new Server().url("/"));
    }
}
