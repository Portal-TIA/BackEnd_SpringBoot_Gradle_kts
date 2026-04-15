package com.myCompany.web.config;


import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class OracleDataSourceConfig {

    @Bean(name = "oracleDataSource") // 이름을 명확하게 지정해야 나중에 MyBatis 설정에서 햇갈리지 않는다.
    @ConfigurationProperties(prefix = "storage.oracle") // application.yaml의 storage.oracle 설정 읽어온다. 계층구조 일치하는지 확인
    public DataSource oracleDataSource() {
        // HikariCP를 사용하도록 타입 명시
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .build();
    }
}
