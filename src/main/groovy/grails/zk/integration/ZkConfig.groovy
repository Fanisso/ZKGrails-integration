package grails.zk.integration

import org.springframework.boot.web.servlet.ServletRegistrationBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.zkoss.zk.au.http.DHtmlUpdateServlet
import org.zkoss.zk.ui.http.DHtmlLayoutServlet

@Configuration
class ZkConfig {

    @Bean
    ServletRegistrationBean zkLoaderServlet() {
        ServletRegistrationBean registration = new ServletRegistrationBean(new DHtmlLayoutServlet(), "*.zul")
        registration.setLoadOnStartup(1)
        registration.addInitParameter("update-uri", "/zkau")
        return registration
    }

    @Bean
    ServletRegistrationBean zkAuServlet() {
        ServletRegistrationBean registration = new ServletRegistrationBean(new DHtmlUpdateServlet(), "/zkau/*")
        registration.setLoadOnStartup(2)
        return registration
    }
}

