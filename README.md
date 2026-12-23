# Spring Boot multi-module application example  

> **Branch `tdl-124-multimodule-fixture`:** test fixture for TDL-124 (Java reports in every module's build folder). See [TDL-124 test fixture](#tdl-124-test-fixture) at the end.

This project shows you how can you modularize a Spring Boot application with Maven and how can you use some of the modules as libraries in other Spring Boot applications. Note that the project structure of this example is intended to be used to learn and play with these concepts. When you are building a real application you should think what makes sense for your project. For small projects, do not forget the KISS principle. For complex projects, a well-organized application is a must. In any approach, you need to always take into consideration the maintainability of your project.

**Overview about Spring Boot application context:**

As you should know the Spring application context contains all the beans that makes up the application (e.g. controllers, services, repositories, etc). You can register beans to your Spring Boot application context using the annotation `@Configuration`  in any class in order to act as a beans factory.  The annotated classes can contain factory methods annotated with  `@Bean`  whose return objects are automatically added to the application context by Spring. Another way to register  beans is using the annotation `@ComponentScan(basePackages="base.package.to.search")` along with `@Configuration` to specify the packages that you want to be scanned. It will look through all classes in the specified base package (if nothing is specified it will search the current package and all its sub packages) and load an instance of each class that is annotated with one of Spring’s stereotype annotations (e.g. `@Component`, `@Service`, etc) into the application context.

The `@SpringBootApplication` annotation used in the entry point Spring Boot application class is equivalent to using `@Configuration`, `@EnableAutoConfiguration` and `@ComponentScan`.   The auto-configuration feature allows a `@Configuration` class to be automatically discovered by Spring. Additional `@Conditional` annotations can be used to constrain when the auto-configuration should apply. 

**Multi-module project structure:**

Taking the above overview into account, let's look and take some conclusions about this project structure! As you can see in the code,  the Spring Boot entry point application class ([WebApplication.java](/web/src/main/java/example/api/WebApplication.java)) is defined in the *web module* (responsible for the application boot) and it is under the package `example.api`. Therefore, all the Spring configurations and beans/components defined in that package (and in its sub-packages) will be detected and taken into account for the application context.  The *core module* and the *common module* are examples of this. On the other hand, the *mail-lib module* and the *security-lib module* are in different packages (`example.mail` /` example.security`) and for that reason we need to have other strategies for importing the Spring configurations and components into the correct application context. These modules can be easily adapted for use in other applications (e.g. imagine that you need to have some libraries shared across multiple applications in your organization/company). Options for importing the modules:

a) Using `@Import` annotation
- This annotation is used to import specific configuration classes and will import all beans that come with them (declared by `@ComponentScan` or `@Bean` annotations). In the *mail-lib module* a custom annotation `@EnableMail`  is being used as a wrapper to add the `@Import(MailConfiguration.class)` annotation that imports our configuration class. This strategy is mainly used for modules that contain business logic.

b) Using Auto-Configuration
- If you want to load a module automatically instead of hard-coding the import, you can use the Spring Boot’s auto-configuration feature. To make the configuration an auto-configuration, you must list it in the file  `META-INF/spring.factories` (check the [spring.factories](/security-lib/src/main/resources/META-INF/spring.factories) file in the *security-lib module*). Spring Boot searches through all  `spring.factories`  files it finds on the classpath and loads the configurations declared within. This strategy is mainly used for importing technical modules (like security or logging/monitoring features).

**System requirements**  
- JDK 11      
- Maven      
- Docker  
      
## How to build and run   
*With docker*: 

Execute the provided script [run-docker.sh](run-docker.sh) or run directly the following commands to build and run the docker image:  `docker build -t app-example-image . && docker run --name app-example-container -p 8080:8080 app-example-image`   

 *Without docker*:
 
 Build and generate the artifact file with the maven command `mvn clean package` and then run the maven spring boot plugin     
 `mvn spring-boot:run` (or the java command `java -jar <jar file location>`).  
   
The application will be accessible at [http:localhost:8080](http:localhost:8080) (note that the configured application context path is /api).


## References

[https://docs.spring.io/spring-boot/docs/2.1.13.RELEASE/reference/html/using-boot-using-springbootapplication-annotation.html](https://docs.spring.io/spring-boot/docs/2.1.13.RELEASE/reference/html/using-boot-using-springbootapplication-annotation.html)

[https://docs.spring.io/spring-boot/docs/2.1.13.RELEASE/reference/html/using-boot-auto-configuration.html](https://docs.spring.io/spring-boot/docs/2.1.13.RELEASE/reference/html/using-boot-auto-configuration.html)

[https://docs.spring.io/spring-boot/docs/2.1.12.RELEASE/reference/html/boot-features-developing-auto-configuration.html](https://docs.spring.io/spring-boot/docs/2.1.12.RELEASE/reference/html/boot-features-developing-auto-configuration.html)

[https://reflectoring.io/spring-boot-starter/](https://reflectoring.io/spring-boot-starter/)

[https://reflectoring.io/spring-boot-modules/](https://reflectoring.io/spring-boot-modules/)

[https://www.baeldung.com/spring-boot-configuration-metadata](https://www.baeldung.com/spring-boot-configuration-metadata)

[https://docs.spring.io/spring-boot/docs/current/reference/html/appendix-configuration-metadata.html#configuration-metadata-annotation-processor](https://docs.spring.io/spring-boot/docs/current/reference/html/appendix-configuration-metadata.html#configuration-metadata-annotation-processor)

[https://plugins.jetbrains.com/plugin/10229-spring-assistant](https://plugins.jetbrains.com/plugin/10229-spring-assistant)


## TDL-124 test fixture

This branch turns the example into a multi-module test repository for the whitebox Java tools (jacoco, spotbugs, checkstyle, pmd, owasp-depcheck, def_use, coverage_delta). Every module has real code and tests, so every module writes its own reports in its own `target/`. Nothing is written to the top folder's `target/`. The poms do **not** set up any of the tools: the scanner adds them itself.

**Changes from `master`**
- Java version raised from 1.8 to 11, so it can run on a Java 11, 17 or 21 runtime (build checked on JDK 17 and JDK 21 with `--release 11`). It no longer builds on JDK 8. Lombok was removed from `mail-lib`, because Lombok 1.18.10 (from Spring Boot 2.2.4) does not run on new JDKs and `mail-lib` did not compile.
- `common`: `CustomerDto`, `CustomerNotFoundException`, `InvalidCustomerException`, `EmailValidator`, `Names` and the `CustomerApi` interface (they were empty `package-info.java` files).
- `core`: `Customer` entity, `CustomerMapper`, `InMemoryCustomerRepository` and `CustomerService` (they were empty `package-info.java` files).
- `mail-lib`: constructor injection, a text check and `resolveSubject`.
- `security-lib`: `BasicAuthUser` helper.
- `web`: customer endpoints (`GET /v1/customer/guest/customers[/{id}]`, `POST` and `DELETE /v1/customer/admin/customers`) and `ApiExceptionHandler`.
- Tests in every module (45 in total).

**Expected results** (local run, JDK 17 and 21, jacoco 0.8.14, spotbugs-maven-plugin 4.9.8.1, checkstyle plugin 3.6.0 with its default `sun_checks`, pmd plugin 3.27.0 with its default rules)

| Module | jacoco lines | spotbugs | checkstyle | pmd |
|---|---|---|---|---|
| common | 49/53 | 3 | 67 | 4 |
| core | 69/69 | 3 | 65 | 4 |
| mail-lib | 20/20 | 1 | 19 | 1 |
| security-lib | 24/24 | 1 | 18 | 1 |
| web | 48/50 | 1 | 30 | 1 |

The scanner's own rule sets may give other counts. What matters for TDL-124 is that every module shows up in the combined report, with findings or coverage.

**Seeded findings**, so that no module can give an empty report:
- PMD `UnnecessaryModifier`: `public` on the methods of the `CustomerApi`, `CustomerRepository` and `MailService` interfaces.
- PMD `UselessParentheses`: `CustomerController.createCustomer` and `BasicAuthUser.userName`.
- spotbugs `DM_DEFAULT_ENCODING`: `BasicAuthUser.userName`.

The other spotbugs findings are real: `EI_EXPOSE_REP`/`EI_EXPOSE_REP2` on the `Date` fields and Spring constructor injection, and `NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE` in the original `LoggerConfiguration`.

**Run it yourself**

```
mvn clean org.jacoco:jacoco-maven-plugin:0.8.14:prepare-agent verify org.jacoco:jacoco-maven-plugin:0.8.14:report com.github.spotbugs:spotbugs-maven-plugin:4.9.8.1:spotbugs org.apache.maven.plugins:maven-checkstyle-plugin:3.6.0:checkstyle org.apache.maven.plugins:maven-pmd-plugin:3.27.0:pmd
```

Reports: `<module>/target/site/jacoco/jacoco.xml`, `<module>/target/spotbugsXml.xml`, `<module>/target/checkstyle-result.xml`, `<module>/target/pmd.xml`.
