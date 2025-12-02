package co.mil.fac.cetad.app.infrastructure.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String INFO_TITLE = "Microservice Products";
    private static final String INFO_DESCRIPTION = "Microservice API REST Products CETAD Store";
    private static final String INFO_VERSION = "1.0.0";
    private static final String CONTACT_NAME = "Julio Martinez";
    private static final String CONTACT_EMAIL = "juliomzarate5@gmail.com";
    private static final String DOCS_DESCRIPTION = "FAC CETAD Store";
    private static final String DOCS_URL = "https://fac.mil.co";

    @Bean
    public OpenAPI apiDocConfig() {
        return new OpenAPI()
                .info(new Info()
                        .title(INFO_TITLE)
                        .description(INFO_DESCRIPTION)
                        .version(INFO_VERSION)
                        .contact(new Contact()
                                .name(CONTACT_NAME)
                                .email(CONTACT_EMAIL))
                )
                .externalDocs(new ExternalDocumentation()
                        .description(DOCS_DESCRIPTION)
                        .url(DOCS_URL))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("Bearer Authentication", createAPIKeyScheme()));
    }

    private SecurityScheme createAPIKeyScheme() {
        return new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .bearerFormat("JWT")
                .scheme("bearer");
    }
}

