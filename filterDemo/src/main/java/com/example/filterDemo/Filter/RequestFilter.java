package com.example.filterDemo.Filter;

import java.io.BufferedReader;
import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @Component
public class RequestFilter  implements Filter{
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,FilterChain chain)throws IOException,ServletException
    {
        HttpServletRequest httpRequest=
    (HttpServletRequest) request;
    HttpServletResponse httpResponse=
    (HttpServletResponse) response;
    BufferedReader reader=httpRequest.getReader();
    StringBuilder s=new StringBuilder();
    String Line=reader.readLine();
    while(Line!=null)
    {
        s=s.append(Line);
        Line =reader.readLine();
    }
    System.out.println(s);
    chain.doFilter(request,response);
    }
}
