package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
@ComponentScan("org.example")
public class AppConfig {

    @Bean
    Connection getConnection() throws SQLException {
        String url ="jdbc:sqlite:C:\\Users\\Subashree\\OneDrive\\Documents\\skillnetguidewire\\users.db";
        Connection conn = DriverManager.getConnection(url);
        return conn;
    }
}
