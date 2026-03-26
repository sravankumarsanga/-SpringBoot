package com.app.entity;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@ComponentScan(basePackages ="com.app.entity")
@Configuration
@EnableTransactionManagement
public class AppConfig {
	@Bean
	public DataSource getDataSource()
	{
	     DriverManagerDataSource dmds = new DriverManagerDataSource();
		 dmds.setDriverClassName("com.mysql.cj.jdbc.Driver");
         dmds.setUrl("jdbc:mysql://localhost:3306/springjdbc");
		 dmds.setUsername("root");
		 dmds.setPassword("mysql1234");
	     return dmds;
	     
	}
	@Bean
	public NamedParameterJdbcTemplate namedParameterJdbcTemplate() {
	    return new NamedParameterJdbcTemplate(getDataSource());
	}


	@Bean
	public JdbcTemplate jdbcTemplate() {
		return new JdbcTemplate(getDataSource());
	}

	@Bean
	public DataSourceTransactionManager getTransactionManager() {
		return new DataSourceTransactionManager(getDataSource());
	}
	 
}
