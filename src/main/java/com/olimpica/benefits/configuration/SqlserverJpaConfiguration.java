package com.olimpica.benefits.configuration;

import com.olimpica.benefits.model.LogOutput;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Objects;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackageClasses = LogOutput.class,
        entityManagerFactoryRef = "sqlserverEntityManagerFactory",
        transactionManagerRef = "sqlserverTransactionManager"
)
@Profile("!local")
public class SqlserverJpaConfiguration {

    @Bean
    public LocalContainerEntityManagerFactoryBean sqlserverEntityManagerFactory(
        @Qualifier("sqlserverDataSource") DataSource dataSource,
        EntityManagerFactoryBuilder builder) {
            return builder
                .dataSource(dataSource)
                .packages(LogOutput.class)
                .build();
    }

    @Bean
    public PlatformTransactionManager sqlserverTransactionManager(
        @Qualifier("sqlserverEntityManagerFactory") LocalContainerEntityManagerFactoryBean sqlserverEntityManagerFactory) {
            return new JpaTransactionManager(Objects.requireNonNull(sqlserverEntityManagerFactory.getObject()));
    }

}
