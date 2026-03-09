package dev.golibe_fx.user_profile_microservice.infrastructure.config;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
class DbMetaLogger {

    DbMetaLogger(DataSource ds) throws Exception {
        try (var conn = ds.getConnection()) {
            var meta = conn.getMetaData();
            System.out.println("DB Product Name    : " + meta.getDatabaseProductName());
            System.out.println("DB Product Version : " + meta.getDatabaseProductVersion());
            System.out.println("Driver Name        : " + meta.getDriverName());
            System.out.println("Driver Version     : " + meta.getDriverVersion());
        }
    }
}
