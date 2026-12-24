package th.ac.cdti.rottenpotatoes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Boots the web application: Tomcat, Spring MVC, Thymeleaf, validation and springdoc. */
@SpringBootApplication
public class RottenPotatoesApplication {

  public static void main(String[] args) {
    SpringApplication.run(RottenPotatoesApplication.class, args);
  }
}
