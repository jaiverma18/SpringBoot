package com.example.filterDemo.Configuration;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.filterDemo.Filter.DummyFilter;

@Configuration
public class FilterConfiguration {
    
    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilterBean()
    {
        FilterRegistrationBean<DummyFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new DummyFilter());
        registrationBean.addUrlPatterns("/api/*");
        registrationBean.setOrder(1);;
        return registrationBean;
    }
}
