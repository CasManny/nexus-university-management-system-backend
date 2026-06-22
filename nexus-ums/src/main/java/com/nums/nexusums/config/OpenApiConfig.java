package com.nums.nexusums.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Nexus University Management System API",
                version = "v1.0.0",
                description = """
                        REST API for the Nexus University Management System (NUMS).

                        Features:
                        - Authentication & Authorization
                        - Admissions Management
                        - Student Management
                        - Course Registration
                        - Academic Records
                        - Payment Processing
                        - Result Management
                        - Administrative Operations
                        """,
                contact = @Contact(
                        name = "Sabastine Chukwuajah",
                        email = "chukwuajahsabastinedev@gmail.com",
                        url = "https://github.com/CasManny"
                ),
                license = @License(
                        name = "MIT License",
                        url = "https://opensource.org/licenses/MIT"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Local Development Server"
                ),
                @Server(
                        url = "https://api.nexusums.com",
                        description = "Production Server"
                )
        },
        security = {
                @SecurityRequirement(name = "bearerAuth")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT Authentication. Enter your access token without the 'Bearer ' prefix.",
        scheme = "bearer",
        bearerFormat = "JWT",
        type = SecuritySchemeType.HTTP,
        in = SecuritySchemeIn.HEADER
)
public class OpenApiConfig {
}