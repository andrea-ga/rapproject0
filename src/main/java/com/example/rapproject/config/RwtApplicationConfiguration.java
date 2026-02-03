package com.example.rapproject.config;

import java.util.HashMap;
import java.util.Map;

import org.eclipse.rap.rwt.application.Application;
import org.eclipse.rap.rwt.application.Application.OperationMode;
import org.eclipse.rap.rwt.application.ApplicationConfiguration;
import org.eclipse.rap.rwt.client.WebClient;
import org.springframework.stereotype.Component;

import com.example.rapproject.RAPEntryPoint;

@Component
public class RwtApplicationConfiguration implements ApplicationConfiguration {

	@Override
	public void configure(Application application) {
		Map<String, String> properties = new HashMap<String, String>();
        properties.put(WebClient.PAGE_TITLE, "CAPTURE_GTM_0");
        
        application.addEntryPoint("/rap", RAPEntryPoint.class, properties);
        application.setOperationMode( OperationMode.SWT_COMPATIBILITY );
	}
	
}
