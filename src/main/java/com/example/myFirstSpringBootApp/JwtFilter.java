package com.example.myFirstSpringBootApp;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {
	
	@Autowired
	JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String auth = request.getHeader("Authorization");
		
		if(auth != null && auth.startsWith("Bearer ")) {
			String token = auth.substring(7); //"Bearer " is 7 in length so, the token can be accessed from 7th index
			
			if(jwtUtil.validateToken(token)) {
				String userName = jwtUtil.extractName(token);
				var aut = new UsernamePasswordAuthenticationToken(userName,null,List.of());
				SecurityContextHolder.getContext().setAuthentication(aut);
				
			}
		}
		filterChain.doFilter(request, response);
		
	}

}
