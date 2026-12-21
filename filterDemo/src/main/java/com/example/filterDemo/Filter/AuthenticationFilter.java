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
@Order(2)
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
                long startTime=System.currentTimeMillis();
        HttpServletResponse httpResponse=(HttpServletResponse) response;
        HttpServletRequest httpRequest=(HttpServletRequest) request;

        String s=httpRequest.getHeader("token");
        String apiKey=httpRequest.getHeader("X-api-key");
        if(apiKey==null||!apiKey.equals("secretkey123"))
        {
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.getWriter().write(
                "{\n" + 
                                        "    \"message\": \"Wrong api key given\"\n" + //
                                        "}"
            );
            return;
        }
        if(s==null||!s.equals("12345"))
        {
        httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return;    
        }
        try{
        chain.doFilter(request,response);
        }
        finally
        {
            System.out.println("Total time taken by our api :"+(System.currentTimeMillis()-startTime));     
        }
    }
}

    

