**UTILITY-SERVICE PROJECT**

    A spring-boot backend application that is made to demonstrate the development including authentication, role-based-access, multi-tenancy, database-migrations, email integration and environment-based configurations.

**FEATURES**

        1. JWT-based Authentication & Authorization
        2. Multi-Tenant Architecture Support
        3. PostgreSQL Integration
        4. Liquibase Migration Support
        5. Email Service Integration (Java Mail Sender)
        6. Environment-Based Configuration
        7. RESTful APIs
        8. Global Exception Handling
        9. Request Validation
        10. And many more.

**TECH-STACK**

    1. Java (17)
    2. Spring Boot
    3. Spring Security
    4. Spring Data JPA / Hibernate
    5. PostgreSQL
    6. Liquibase
    7. Maven

**PRE-REQUISITES**

    • Java 17+
    • Spring 4.0.6
    • Maven 3.9+
    • PostgreSQL - pgAdmin-4
    • Git

**GETTING STARTED**

    1. Clone Repository
        git clone https://github.com/anshulangolkar-coditas/ConnectingYou.git
        
    2. Create Environment File
        Create a .env file in the project-root(as per groupID) and copy the contents of .env.examples file.
            cp .env.examples .env

**CONFIGURE ENVIRONMENT VARIABLES**

    • DATABASE_URL               ->      PostgresSQL database URL
    • DATABASE_USER              ->      PostgresSQL database username
    • DATABASE_PASSWORD          ->      PostgresSQL database password
    • DATABASE_DRIVER            ->      Database driver name 
    • DATABASE_DIALECT           ->      Hibernate property to show-sql
    • JWT_SECRET_KEY             ->      JWT secret key
    • LIQUIBASE_CHANGELOG        ->      ChangeLog file path of Liquibase.
    • SPRING_MAIL_HOST           ->      SMTP Host
    • SPRING_MAIL_PORT           ->      SMTP Port
    • SPRING_MAIL_USERNAME       ->      Email username
    • SPRING_MAIL_PASSWORD       ->      Email password

**CREATE DATABASE**

    Create a PostgresSQL database and update the datasource properties in the .env files.
    Example: CREATE DATABASE utility_service

**RUN THE APPLICATION**

    Using Maven command: 
        mvn spring-boot:run (or) mvn clean install & java-jar target/*.jar

**DATABASE MIGRATIONS**

    This project supports database versioning through Liqubase.
    Migration scripts should be placed in the configured migration directory.

**EMAIL CONFIGURATION**

    The application supports email notifications through SMTP.
    For Gmail SMTP:
        MAIL_HOST=smtp.gmail.com
        MAIL_PORT=587
        MAIL_SMTP_AUTH=true
        MAIL_SMTP_STARTTLS_ENABLED=true
    Use an App Password instead of your regular Gmail password.

**MULTI-TENANCY**

    The application is designed to support Hibernate Multi-Tenancy.
    Configure the strategy through:
        spring.jpa.properties.hibernate.multiTenancy=SCHEMA
    Depending on the implementation, tenant isolation can be achieved using separate schemas, databases, or discriminator columns.

**CONTRIBUTING**

    Contributions, improvements and suggestions are always welcome.
    Fee free to fork the repository and submit a pull request.

**AUTHOR**

    Mr. Anshul Angolkar
    In guidance of: Mr. Ankush Bharambe