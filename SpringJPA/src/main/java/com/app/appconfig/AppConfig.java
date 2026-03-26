package com.app.appconfig;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.*;
import org.springframework.orm.jpa.*;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@ComponentScan("com.app")
@EnableTransactionManagement
public class AppConfig {

	@Bean
	public DataSource dataSource() {
	    HikariDataSource ds = new HikariDataSource();
	    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");  
	    ds.setJdbcUrl("jdbc:mysql://localhost:3306/springJpa"); 
	    ds.setUsername("root");
	    ds.setPassword("mysql1234");
	    return ds;
	}

	@Bean
	public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
	    LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
	    emf.setDataSource(dataSource);
	    emf.setPackagesToScan("com.app.entity");

	    HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
	    emf.setJpaVendorAdapter(vendorAdapter);

	    Properties props = new Properties();
	    props.put("hibernate.hbm2ddl.auto", "update");
	    props.put("hibernate.show_sql", "true");
	    // ❌ REMOVE THIS if you added it:
	    // props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

	    emf.setJpaProperties(props);
	    return emf;
	}

    @Bean
    public JpaTransactionManager transactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}
