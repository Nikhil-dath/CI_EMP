package com.testdatabase.TestRdsdatabase;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Arrays;

@Configuration
public class DatabaseCheck {

    @Bean
    CommandLineRunner checkDatabase(
            DataSource dataSource,
            Environment environment) {

        return args -> {

            // Check active Spring profiles
            System.out.println("ACTIVE PROFILES: " +
                    Arrays.toString(environment.getActiveProfiles()));

            // Check actual database connection
            try (Connection connection = dataSource.getConnection()) {

                System.out.println("Connected database: " +
                        connection.getCatalog());

                System.out.println("Connected URL: " +
                        connection.getMetaData().getURL());
            }
        };
    }
}