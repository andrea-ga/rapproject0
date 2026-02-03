package com.example.rapproject.config;

import org.eclipse.rap.rwt.engine.RWTServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class RwtServletConfiguration {
	
	@Bean
	public ServletRegistrationBean<RWTServlet> rwtServlet() {
		var bean = new ServletRegistrationBean<>(new RWTServlet());
		bean.addUrlMappings("/rap");
		
		return bean;
	}
}
