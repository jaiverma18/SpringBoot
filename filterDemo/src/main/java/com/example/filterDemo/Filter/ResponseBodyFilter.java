package com.example.filterDemo.Filter;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @Component
public class ResponseBodyFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)throws IOException,ServletException
    {
       HttpServletRequest httpRequest
       =(HttpServletRequest) request;
        HttpServletResponse httptResponse
        =(HttpServletResponse) response;
       ContentCachingResponseWrapper wrappedResponse
       =new ContentCachingResponseWrapper(httptResponse);
        chain.doFilter(request,wrappedResponse);
      byte[] bytesOfBody=wrappedResponse.getContentAsByteArray();
      String OriginalBody=new String(bytesOfBody);
      String modified=
       """
      {
        "original Response" : %s,
        "app Name" : "Instagram"
        }
      """.formatted(OriginalBody);
      wrappedResponse.resetBuffer();
      wrappedResponse.getWriter().write(modified);
        wrappedResponse.copyBodyToResponse();
      
    }
}
