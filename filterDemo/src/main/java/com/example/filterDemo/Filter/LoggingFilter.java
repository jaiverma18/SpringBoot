package com.example.filterDemo.Filter;

import java.io.IOException;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class LoggingFilter implements Filter     {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
       
                long startTime=System.currentTimeMillis();
        HttpServletRequest httpRequest=
        (HttpServletRequest) request;
        HttpServletResponse httpResponse=
        (HttpServletResponse)response;
        System.out.println("Incoming Request:- "+ httpRequest.getMethod() + " " + httpRequest.getRequestURI());     
        
        try{
            chain.doFilter(request,response);
        }
        finally{
        System.out.println("Response status:-"+httpResponse.getStatus());
        long totalTime=System.currentTimeMillis()-startTime;
        System.out.println("Total Time Taken By The api: "+totalTime);
       }
    }
    
}
