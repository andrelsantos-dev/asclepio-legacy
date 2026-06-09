package br.com.asclepio.auth.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.BeanIds;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import br.com.asclepio.auth.security.CustomUserDetailsService;
import br.com.asclepio.auth.security.JwtAuthenticationEntryPoint;
import br.com.asclepio.auth.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(
        securedEnabled = true,
        jsr250Enabled = true,
        prePostEnabled = true
)
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	@Autowired
    CustomUserDetailsService customUserDetailsService;

    @Autowired
    private JwtAuthenticationEntryPoint unauthorizedHandler;

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    @Override
    public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
        authenticationManagerBuilder
                .userDetailsService(customUserDetailsService)
                .passwordEncoder(passwordEncoder());
    }

    @Bean(BeanIds.AUTHENTICATION_MANAGER)
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
    	//Cross-origin resource sharing (CORS)(ou compartilhamento de recursos de origem cruzada)
    	//é uma especificação de uma tecnologia de navegadores que define meios para um servidor
    	//permitir que seus recursos sejam acessados por uma página web de um domínio diferente.
    	
    	//CORS must be processed before Spring Security because the pre-flight request
    	//will not contain any cookies (i.e. the JSESSIONID). 
    	//If the request does not contain any cookies and Spring Security is first,
    	//the request will determine the user is not authenticated 
    	//(since there are no cookies in the request) and reject it.
    	http.cors();//WebMvcConfig.java
    	
    	// Disable CSRF (cross site request forgery)
    	http.csrf().disable();
    	
    	//enable frame to H2 test
    	http.headers().frameOptions().disable();
    	
    	//configuracao do ponto de entrada em casos de servico nao autorizado
    	http.exceptionHandling().authenticationEntryPoint(unauthorizedHandler);
    	
    	// No session will be created or used by spring security
    	http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    	
    	// Entry points
    	http.authorizeRequests()
    	.antMatchers("/", "/favicon.ico", "/**/*.png", "/**/*.gif", "/**/*.svg", "/**/*.jpg", "/**/*.html", "/**/*.css", "/**/*.js")
                .permitAll().
        antMatchers("/api/auth/**")
        		.permitAll().
        //h2 console to tests
		antMatchers("/console/**")
        		.permitAll()
          // Swagger UI endpoints
        .antMatchers("/v2/api-docs", "/configuration/**", "/swagger-resources/**", "/swagger-ui.html", "/webjars/**").permitAll()
		 // Disallow everything else.
	    .anyRequest().authenticated();
        		
        // If a user try to access a resource without having enough permissions
//        http.exceptionHandling().accessDeniedPage("/login");
        
        // Add our custom JWT security filter
        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

    }
}
