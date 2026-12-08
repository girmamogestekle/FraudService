package com.fraud.application.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

import java.util.Collection;
import java.util.List;

@Configuration
@EnableMongoAuditing
@EnableConfigurationProperties(MongoDbProperties.class)
public class MongoConfig extends AbstractMongoClientConfiguration {

    private final MongoDbProperties mongoDbProperties;

    public MongoConfig(MongoDbProperties mongoDbProperties){
        this.mongoDbProperties = mongoDbProperties;
    }

    @Override
    protected String getDatabaseName(){
        return mongoDbProperties.database();
    }

    @Override
    protected void configureClientSettings(MongoClientSettings.Builder builder){
        builder.applyConnectionString(new ConnectionString(mongoDbProperties.uri()));
    }

    @Override
    protected boolean autoIndexCreation() {
        return true;
    }

    @Override
    protected Collection<String> getMappingBasePackages() {
        return List.of("com.fraud.domain.entities");
    }
}
