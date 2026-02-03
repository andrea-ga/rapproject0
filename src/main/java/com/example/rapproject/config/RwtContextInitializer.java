package com.example.rapproject.config;

import org.eclipse.rap.rwt.application.ApplicationConfiguration;
import org.eclipse.rap.rwt.application.ApplicationRunner;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.stereotype.Component;

import jakarta.annotation.PreDestroy;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;

@Component
public class RwtContextInitializer implements ServletContextInitializer {
	
	private ApplicationConfiguration applicationConfiguration;
	private ApplicationRunner applicationRunner;
	
	public RwtContextInitializer(ApplicationConfiguration applicationConfiguration) {
		this.applicationConfiguration = applicationConfiguration;
	}

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		applicationRunner = new ApplicationRunner(applicationConfiguration, servletContext);
		applicationRunner.start();
	}
	
	@PreDestroy
	public void destroy() {
		if(applicationRunner != null) {
			try {
				applicationRunner.stop();
			} finally {
				applicationRunner = null;
			}
		}
	}
}
