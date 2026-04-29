package com.ktdsuniversity.edu.exceptions.handlers;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.AccessDeniedException;

import org.springframework.security.config.web.server.ServerHttpSecurity.HttpsRedirectSpec;
import org.springframework.security.web.access.AccessDeniedHandler;

import com.ktdsuniversity.edu.common.utils.AuthUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthorizationDeniedExceptionHandler implements AccessDeniedHandler {
	

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			org.springframework.security.access.AccessDeniedException accessDeniedException)
			throws IOException, ServletException {
		boolean isApiRequest = request.getServletPath().startsWith("/api/");
		
		// AuthorizationDeniedException이 발생한 위치가 "/api/"라면 JSON으로 에러메시지를 전달.
		if(isApiRequest) {
			
			response.setCharacterEncoding("UTF-8");
			response.setContentType("application/json");
			
			PrintWriter writer = response.getWriter();
			writer.append("ddd");
			writer.flush();
			return;
		}
		// AuthorizationDeniedException이 발생한 위치가 "/api/"가 아니라면(JSP Template) ErrorPage 전달.
		else {
			if(AuthUtils.isAuthenticated()) {
				String viewPath = "/WEB-INF/views/errors/403.jsp";
				request.setAttribute(null, accessDeniedException);
				RequestDispatcher requestDispatcher = request.getRequestDispatcher("");
				requestDispatcher.forward(request, response);
				return;
			}
			String viewPath = "/WEB-INF/views/members/login.jsp";
			
			RequestDispatcher requestDispatcher = request.getRequestDispatcher(viewPath);
			requestDispatcher.forward(request, response);
			return;
		}
		
		
	}

}
