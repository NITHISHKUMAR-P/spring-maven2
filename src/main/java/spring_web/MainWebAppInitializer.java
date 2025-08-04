package spring_web;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.*;

public class MainWebAppInitializer implements WebApplicationInitializer{

	@Override

	public void onStartup(ServletContext servletContext) throws ServletException {

		AnnotationConfigWebApplicationContext context 

			= new AnnotationConfigWebApplicationContext();

		context.register(WebConfig.class);

		// Create and register the DispatcherServlet

		DispatcherServlet servlet = new DispatcherServlet(context);

		ServletRegistration.Dynamic registration 

			= servletContext.addServlet("app", servlet);

		registration.setLoadOnStartup(1);

		registration.addMapping("/");

	}

}
 
