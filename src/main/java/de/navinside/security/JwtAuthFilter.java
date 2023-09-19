package de.navinside.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.io.IOException;



public class JwtAuthFilter extends AbstractAuthenticationProcessingFilter {

    private final AuthService authService;

    public JwtAuthFilter(AuthService authService) {
        super(AntPathRequestMatcher.antMatcher("/api/**"));
        this.authService = authService;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException, ServletException {
        // Allow Login by returning null
        if (request.getRequestURI().equals("/api/login")) {
            return null;
        }

        String token = AuthService.extractToken(request);
        if (token == null) {
            logger.warn("JWT token is missing");
            throw new BadCredentialsException("No JWT token found in the request.");
        }

        Authentication authentication = null;
        try {
            authentication = authService.authenticate(token);
        } catch (Exception e){
            logger.warn("JWT token is wrong");
            throw new BadCredentialsException("JWT token is wrong.");
        }

        return authentication;
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
        SecurityContextHolder.getContext().setAuthentication(authResult);
        chain.doFilter(request, response);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException, ServletException {
        response.setStatus(401);

    }


}
