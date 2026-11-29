package ec.edu.espe.webservices;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
public class WebServices {

    public static void main(String[] args) {
        SpringApplication.run(WebServices.class, args);
    }

    @Bean
    public CommandLineRunner checkDatabaseConnection(MongoTemplate mongoTemplate) {
        return args -> {
            try {
                mongoTemplate.getDb().getName();
                System.out.println("System connected to MongoDb Database");
                System.out.println("Daniel's computers store server is running on port 3000");
            } catch (Exception error) {
                System.err.println("MongoDB error: " + error.getMessage());
            }
        };
    }
}
