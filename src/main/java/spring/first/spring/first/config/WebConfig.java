package spring.first.spring.first.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import spring.first.spring.first.security.JwtFilter;

@Configuration
public class WebConfig {

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilter() {
        FilterRegistrationBean<JwtFilter> bean =
                new FilterRegistrationBean<>();

        bean.setFilter(new JwtFilter());
        bean.addUrlPatterns("/users/*"); // 🔒 protected routes
        return bean;
    }
}