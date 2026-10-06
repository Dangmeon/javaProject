package com.mini_project.project;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/prd_images/**")
			.addResourceLocations("file:///Users/leedayeon/Documents/Hyundai-Ezwel/eclipse/springBootWorkspace/mini_image/");
	}
	
	
	
}
