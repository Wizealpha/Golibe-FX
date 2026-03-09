package dev.golibe_fx.user_profile_microservice.infrastructure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication(scanBasePackages = {
        "dev.golibe_fx.user_profile_microservice.infrastructure",
        "dev.golibe_fx.util"
})
public class UserProfileServiceApplication {
    private static final Logger LOG = LoggerFactory.getLogger(UserProfileServiceApplication.class);

    public static void main(String[] args) {

        ConfigurableApplicationContext ctx = SpringApplication.run(UserProfileServiceApplication.class, args);
        String postgreSQLUri = ctx.getEnvironment().getProperty("spring.datasource.url");
        LOG.info("Connected to PostgreSQL: {}", postgreSQLUri); // Verify PostgreSQL connection to know which database this microservice is connected to

    }
}
