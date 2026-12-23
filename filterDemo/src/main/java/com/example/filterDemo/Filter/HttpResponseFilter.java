package com.example.filterDemo.Filter;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import jakarta.servlet.http.HttpServletResponse;

// @Component
public class HttpResponseFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)throws IOException,ServletException
    {
       
        HttpServletResponse httptResponse
        =(HttpServletResponse) response;
        String requestId=UUID.randomUUID().toString();
        httptResponse.setHeader("X-Request-Id",requestId);
        chain.doFilter(request,response);
        //We cannot change after the above lines execution because what we get now is read only

    }
}
