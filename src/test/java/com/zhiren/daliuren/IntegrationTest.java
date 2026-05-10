package com.zhiren.daliuren;

import com.zhiren.daliuren.config.AsyncSyncConfiguration;
import com.zhiren.daliuren.config.DatabaseTestcontainer;
import com.zhiren.daliuren.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        DaliurenApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.zhiren.daliuren.config.JacksonHibernateConfiguration.class,
    }
)
@ImportTestcontainers(DatabaseTestcontainer.class)
public @interface IntegrationTest {}
