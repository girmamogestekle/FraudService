package com.fraud.application.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.mongodb")
public record MongoDbProperties (
        String uri,
        String database
) {
    public MongoDbProperties {
        if(uri == null || uri.isBlank()){
            throw new IllegalStateException("app.mongodb.uri must be set");
        }
        if(database == null || database.isBlank()){
            throw new IllegalStateException("app.mongodb.database must be set");
        }
    }
}
