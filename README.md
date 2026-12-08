# Spring Boot Core – Lecture 9

## Topic: @SpringBootApplication & Auto Configuration

This lecture explains how Spring Boot simplifies traditional Spring Core development by reducing manual configuration and automating bean management.

### Key Concepts Covered

#### 1. Spring Core vs Spring Boot
- Traditional Spring Core requires manual configuration.
- Explicit bean management using configuration classes.
- Component scanning and dependency management.
- Spring Boot reduces boilerplate code through auto-configuration.

#### 2. @SpringBootApplication

`@SpringBootApplication` is a combination of three important annotations:

- **@SpringBootConfiguration** – Marks the class as a configuration source.
- **@EnableAutoConfiguration** – Enables Spring Boot's automatic configuration mechanism.
- **@ComponentScan** – Scans the current package and sub-packages for Spring components and beans.

#### 3. Auto Configuration
- Automatically configures beans based on project dependencies.
- Detects libraries available in the classpath.
- Configures embedded Tomcat when Spring Web is included.
- Reduces the need for manual configuration.

#### 4. Conditional Annotations
- **@ConditionalOnClass** – Applies configuration when a specified class is present in the classpath.
- **@ConditionalOnMissingBean** – Creates a bean only when a matching bean is not already available.

#### 5. Spring Boot Starter Parent
- Manages compatible dependency versions.
- Reduces the need to specify versions manually.
- Provides dependency management and default Maven configuration.

### Key Takeaways
- Understanding the internal working of `@SpringBootApplication`.
- Difference between Spring Core and Spring Boot.
- How Spring Boot performs auto-configuration.
- How dependencies influence automatic bean configuration.

### Technologies Used
- Java
- Spring Boot
- Maven
- IntelliJ IDEA

**Learning Goal:** Understand how Spring Boot handles configuration automatically and simplifies application development compared to traditional Spring Core.
