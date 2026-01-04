package com.eazybytes.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * if you do not follow the conventional way of placing controller, service, repo packages
 * you need to specify the location of the packages using annotations like
 * @ComponentScans({@   ComponentScan("com.eazybytes.accounts.controller")} )
 * @EnableJpaRepositories("com.eazybytes.accounts.repository")
 * @EntityScan("com.eazybytes.accounts.model")
 * */

@SpringBootApplication //this annotation means its a main class is present
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(AppConfig.class)
@OpenAPIDefinition(
        info = @Info(
                title = "Accounts Microservice API Documentation",
                description = "EazyBank Acconts microservice RESTAPI documentation",
                version = "v1",
                contact = @Contact(
                        name = "Kim Yu Ngo",
                        email = "kimmy@gmail.com",
                        url = "https://eazybytes.com" //dummy url and data
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://eazybytes.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "EazyBank Accounts Wiki Documentation",
                url = "https://eazybytes.wiki.github.com/docs/accounts-service"
        )
)
public class AccountsApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountsApplication.class, args);
    }

}
