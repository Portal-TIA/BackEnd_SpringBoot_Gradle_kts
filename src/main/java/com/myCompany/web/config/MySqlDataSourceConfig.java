package com.myCompany.web.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import javax.sql.DataSource;

@Configuration
public class MySqlDataSourceConfig {

    // DB 설정 메서드
    @Primary // oracleDataSource 와 mysqlDataSource 두개의 빈이 존재한다. 스프링은 하나의 대표가 있을거라고 예상하고 작동한다.
    @Bean(name = "mysqlDataSource") // YAML 파일의 storage.mysql 하위 설정 바인딩
    @ConfigurationProperties(prefix = "storage.mysql")
    public DataSource mysqlDataSource() {
        // HikariDataSource 타입으로 명시적 생성
        return DataSourceBuilder.create()
                .type(HikariDataSource.class)
                .build();
    }
}
