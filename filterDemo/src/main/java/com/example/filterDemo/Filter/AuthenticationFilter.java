package com.example.filterDemo.Filter;


  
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
public class AuthenticationFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)throws IOException,ServletException
    {
       HttpServletRequest httpRequest
       =(HttpServletRequest) request;
        HttpServletResponse httpResponse
        =(HttpServletResponse) response;
        String token=httpRequest.getHeader("token");
        if(!token.equals("12345"))
        {
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.getWriter().write(
                "{\n" + //
                                        "    \"message\" : \"Authentification failed\"\n" + //
                                        "}"
            );
            return;
        }
        chain.doFilter(request,response);
       
    }
}


