package com.fraud.domain.entities;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;

@Document(value = "frauds")
@NoArgsConstructor
@Getter
@Setter
public class Fraud {

    @Id
    @Field(name = "id")
    @Setter(AccessLevel.NONE)
    private String id;

    @Indexed(unique = true)
    @Field(name = "customerId")
    private Long customerId;

    @Field(name = "isFraudster")
    private Boolean isFraudster;

    @CreatedDate
    @Field(name = "createdDate")
    private Date createdDate;

    @LastModifiedDate
    @Field(name = "lastModifiedDate")
    private Date lastModifiedDate;

}
