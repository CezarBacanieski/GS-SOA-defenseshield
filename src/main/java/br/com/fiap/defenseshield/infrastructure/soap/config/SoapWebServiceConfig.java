package br.com.fiap.defenseshield.infrastructure.soap.config;

import br.com.fiap.defenseshield.infrastructure.soap.endpoint.RiskAlertSoapEndpoint;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class SoapWebServiceConfig extends WsConfigurerAdapter {

    @Bean
    ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "risk-alerts")
    DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema riskAlertsSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("RiskAlertsPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace(RiskAlertSoapEndpoint.NAMESPACE_URI);
        wsdl11Definition.setSchema(riskAlertsSchema);
        return wsdl11Definition;
    }

    @Bean
    XsdSchema riskAlertsSchema() {
        return new SimpleXsdSchema(new ClassPathResource("risk-alerts.xsd"));
    }

    @Bean
    Jaxb2Marshaller riskAlertsMarshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan("br.com.fiap.defenseshield.infrastructure.soap.model");
        return marshaller;
    }

    @Bean
    WebServiceTemplate riskAlertsWebServiceTemplate(
            Jaxb2Marshaller riskAlertsMarshaller,
            @Value("${defenseshield.soap.endpoint}") String soapEndpoint
    ) {
        WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
        webServiceTemplate.setMarshaller(riskAlertsMarshaller);
        webServiceTemplate.setUnmarshaller(riskAlertsMarshaller);
        webServiceTemplate.setDefaultUri(soapEndpoint);
        return webServiceTemplate;
    }
}
