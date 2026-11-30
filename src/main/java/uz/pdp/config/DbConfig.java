package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uz.pdp.DatabaseConnection;

// 2-usul: @Bean(initMethod = "...", destroyMethod = "...")
@Configuration
public class DbConfig {

    @Bean(initMethod = "open", destroyMethod = "close")
    public DatabaseConnection databaseConnection() {
        DatabaseConnection connection = new DatabaseConnection();
        connection.setUrl("jdbc:postgresql://localhost:5432/java_config_db");
        return connection;
    }
}
