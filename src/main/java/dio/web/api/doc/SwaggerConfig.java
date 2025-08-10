 package dio.web.api.doc;

 import io.swagger.v3.oas.models.OpenAPI;
 import io.swagger.v3.oas.models.info.Contact;
 import io.swagger.v3.oas.models.info.Info;
 import org.springframework.context.annotation.Bean;
 import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Djalma Dev - API com Springdoc")
                        .description("Exemplo de documentação com OpenAPI 3 no Spring Boot 3")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Djalma Dev")
                                .email("djalma@email.com")
                                .url("https://github.com/DjalmaDeveloper")
                        )
                );
    }
}
