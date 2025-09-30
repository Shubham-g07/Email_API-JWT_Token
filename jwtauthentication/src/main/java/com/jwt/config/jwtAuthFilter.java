package com.jwt.config;

import com.jwt.Services.CustomUserDetailService;
import com.jwt.helper.jwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class jwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private CustomUserDetailService customUserDetailService;

    @Autowired
    private jwtUtil jwtutil;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String reqTokenHandler = request.getHeader("Authorization");

        String userName = null;
        String jwtToken = null;

        if(reqTokenHandler != null && reqTokenHandler.startsWith("Bearer ")){
            jwtToken = reqTokenHandler.substring(7);
            try{
                userName = jwtutil.extractUsername(jwtToken);
            }catch(Exception e){
                e.printStackTrace();
            }

            if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null){

                UserDetails userDetails = customUserDetailService.loadUserByUsername(userName);
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                usernamePasswordAuthenticationToken.setDetails( new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);

            }else{
                System.out.println("userName Not found / Token is not validated");
            }

        }

        filterChain.doFilter(request, response);
    }
}
