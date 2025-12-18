package com.proofme.manspitub.ProofMeProject.security.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.proofme.manspitub.ProofMeProject.service.UserService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthorizationFilter extends OncePerRequestFilter {

	@Autowired
	private UserService userService;
	@Autowired
	private JwtProvider jwtProvider;
	@Autowired
	private JwtAuthenticationEntryPoint authenticationEntryPoint;

	private String getJwtFromRequest(HttpServletRequest request) {
		String bearerToken = request.getHeader(jwtProvider.TOKEN_HEADER);

		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(JwtProvider.TOKEN_PREFIX))
			return bearerToken.substring(JwtProvider.TOKEN_PREFIX.length());

		return null;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);

			try {
				UsernamePasswordAuthenticationToken authentication = jwtProvider.getAuthentication(token);

				SecurityContextHolder.getContext().setAuthentication(authentication);

			} catch (ExpiredJwtException e) {
				SecurityContextHolder.clearContext();
				authenticationEntryPoint.commence(request, response,
						new InsufficientAuthenticationException("Token expirado", e));
				return; 

			} catch (MalformedJwtException e) {
				SecurityContextHolder.clearContext();
				authenticationEntryPoint.commence(request, response,
						new InsufficientAuthenticationException("Token mal formado", e));
				return;

			} catch (Exception e) {
				SecurityContextHolder.clearContext();
				authenticationEntryPoint.commence(request, response,
						new InsufficientAuthenticationException("Error en autenticación", e));
				return;
			}
		}

		filterChain.doFilter(request, response);
	}

}
