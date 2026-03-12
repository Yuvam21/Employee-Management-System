package com.mph.employee.security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter
{

	private final JwtTokenUtil jwtTokenUtil;
	private final UserDetailsService userDetailsService;
	
	public JwtAuthenticationFilter(JwtTokenUtil jwtTokenUtil, UserDetailsService userDetailsService)
	{
		this.jwtTokenUtil=jwtTokenUtil;
		this.userDetailsService=userDetailsService;
	}
	
	private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException 
	{
		
		String path = request.getServletPath();
		log.info("ServletPath: {}", path);

		if (path.equals("/login") 
		    || path.startsWith("/auth") 
		    || path.equals("/favicon.ico") 
		    || path.startsWith("/css") 
		    || path.startsWith("/js") 
		    || path.startsWith("/images")
		    || path.startsWith("/WEB-INF/views/**")) {
		    filterChain.doFilter(request, response);
		    return;
		}
		String authHeader = request.getHeader("Authorization");
		
		if (authHeader == null) {
	        Cookie[] cookies = request.getCookies();
	        if (cookies != null) {
	            for (Cookie cookie : cookies) {
	                if ("JWT_TOKEN".equals(cookie.getName())) {
	                    authHeader = "Bearer " + cookie.getValue();
	                    break;
	                }
	            }
	        }
	    }
		final String jwt;
		final String username;
		
		log.info("authHeader: {}", authHeader);
		
		if(authHeader == null || !authHeader.startsWith("Bearer"))
		{
			filterChain.doFilter(request, response);
			return;
		}
		
		jwt = authHeader.substring(7);
		
		try {
			log.info("JWT: {}",jwt);
			username = jwtTokenUtil.extractUsername(jwt);
			log.info("Username: {}", username);
			
			if(username!= null && SecurityContextHolder.getContext().getAuthentication()==null)
			{
				UserDetails userDetails = userDetailsService.loadUserByUsername(username);
				
				if(jwtTokenUtil.validateToken(jwt, userDetails))
				{
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
					
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);
				}
				
		}
		}
		catch(Exception e)
		{
			log.error("JWT Authentication failed: {}", e.getMessage());
		}
		filterChain.doFilter(request, response);
	}
	
}
