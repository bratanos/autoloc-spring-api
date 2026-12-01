package org.example.spring4ssa1;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "AutoLoc API",
                description = "API REST de gestion de location de vehicules",
                version = "1.0.0",
                termsOfService = "https://example.com/terms"
        )
)
public class Spring4ssa1Application {

    public static void main(String[] args) {
        SpringApplication.run(Spring4ssa1Application.class, args);
    }

}
