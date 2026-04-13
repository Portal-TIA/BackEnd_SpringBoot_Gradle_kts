package com.myCompany.web.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
// 💡 핵심: 특정 패키지(mapper)의 인터페이스들만 오라클 전용 세션 팩토리를 사용하도록 지정합니다.
@MapperScan(
        basePackages = "com.myCompany.web.repository.mapper",
        sqlSessionFactoryRef = "oracleSqlSessionFactory"
)
public class OracleMyBatisConfig {

    // 1. 오라클 데이터소스: application.properties의 'spring.datasource.oracle' 설정을 바인딩합니다.
    @Bean(name = "oracleDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.oracle")
    public DataSource dataSource() {
        return DataSourceBuilder.create().build();
    }

    // 2. SQL 세션 팩토리: MyBatis의 심장입니다. XML 위치와 데이터소스를 연결합니다. @Qualifier : 동일한 Bean 객체 중에서 어떤걸 선택할지 지정한다.
    @Bean(name = "oracleSqlSessionFactory")
    public SqlSessionFactory sqlSessionFactory(@Qualifier("oracleDataSource") DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sessionFactory = new SqlSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);

        // XML 매퍼 파일의 위치를 지정합니다. (resources/mapper/ 폴더 안의 모든 xml 읽기)
        sessionFactory.setMapperLocations(
                new PathMatchingResourcePatternResolver().getResources("classpath:mapper/**/*.xml")
        );

        // DTO 패키지 경로를 등록하여 XML에서 별칭(Alias)으로 짧게 쓸 수 있게 합니다.
        sessionFactory.setTypeAliasesPackage("com.cx.web.dto");

        // Snake Case (USER_NAME)를 Camel Case (userName)로 자동 변환하는 설정
        org.apache.ibatis.session.Configuration mybatisConfig = new org.apache.ibatis.session.Configuration();
        mybatisConfig.setMapUnderscoreToCamelCase(true);
        sessionFactory.setConfiguration(mybatisConfig);

        return sessionFactory.getObject();
    }

    // 3. SQL 세션 템플릿: 실제 DB 연동 기능을 수행하는 객체입니다.
    @Bean(name = "oracleSqlSessionTemplate")
    public SqlSessionTemplate sqlSessionTemplate(@Qualifier("oracleSqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }

    // 4. 트랜잭션 매니저: 서비스 계층에서 @Transactional("oracleTransactionManager")로 부를 이름입니다.
    @Bean(name = "oracleTransactionManager")
    public PlatformTransactionManager transactionManager(@Qualifier("oracleDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}