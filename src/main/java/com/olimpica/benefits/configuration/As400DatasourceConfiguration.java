package com.olimpica.benefits.configuration;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;

import javax.sql.DataSource;

@Configuration
@Profile("!local")
public class As400DatasourceConfiguration {

    @Bean
    @ConfigurationProperties("spring.datasource.as400")
    public DataSourceProperties as400DataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(destroyMethod = "")
    @ConfigurationProperties("spring.datasource.as400.hikari")
    public DataSource as400DataSource() {
        return new JndiDataSourceLookup()
            .getDataSource(as400DataSourceProperties().getJndiName());
    }

    @Bean
    public JdbcTemplate as400JdbcTemplate(@Qualifier("as400DataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

}
