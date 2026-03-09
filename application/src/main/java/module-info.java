module application{
    exports dev.golibe_fx.user_profile_microservice.application.ports.out;
    exports dev.golibe_fx.user_profile_microservice.application.ports.in;
    exports dev.golibe_fx.user_profile_microservice.application.usecases;
    requires java.base;
    requires transitive domain;

    requires reactor.core;
    requires lombok;
    //requires org.slf4j;
    //requires spring.context;
    //requires spring.beans;
    //requires spring.tx;


    //exports dev.golibe_.user_profile_microservice.application;
    //exports dev.golibe_.user_profile_microservice.application.port.in;
    //exports dev.golibe_fx.user_profile_microservice.application.ports.out;
    //exports dev.golibe_.user_profile_microservice.application.service.impl;
}