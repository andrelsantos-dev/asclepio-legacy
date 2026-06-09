package br.com.asclepio.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 *	Config an Interceptor, on insert/update by jpa that fills the date fields 
 * @author andre
 */
@Configuration
@EnableJpaAuditing
public class AuditingConfig {

}
