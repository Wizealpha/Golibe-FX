open module infrastructure {

    // Spring Boot core
    requires spring.boot;
    requires spring.boot.autoconfigure;

    // Spring Framework
    requires spring.core;
    requires spring.beans;
    requires spring.context;
    requires spring.aop;
    requires spring.web;
    requires spring.tx;
    requires spring.webflux;

    // Spring Data JPA
    requires spring.data.jpa;
    requires spring.data.commons;

    // ORM & Persistence
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires jakarta.transaction;
    requires jakarta.cdi;
    requires jakarta.inject;

    // Validation
    requires jakarta.validation;
    requires org.hibernate.validator;

    // JSON / Serialization
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.annotation;
    requires com.fasterxml.classmate;

    // Messaging / Kafka / Avro
    requires spring.kafka;
    requires kafka.clients;
    requires kafka.avro.serializer;
    requires org.apache.avro;

    // Logging
    requires org.slf4j;

    // Mapping
    requires org.mapstruct;

    // Reactor (lightweight async wrappers)
    requires reactor.core;
    requires org.reactivestreams;

    // Compile-time only
    requires static lombok;

    // Internal modules (ensure these are JPMS modules or remove if not)
    requires transitive domain;
    requires transitive application;
    requires api;
    requires util;
    requires spring.messaging;

    exports dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka;
}