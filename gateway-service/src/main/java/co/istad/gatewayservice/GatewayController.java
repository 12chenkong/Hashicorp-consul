package co.istad.gatewayservice;

import org.springframework.cloud.client.serviceregistry.ServiceRegistry;
import org.springframework.cloud.consul.serviceregistry.ConsulRegistration;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayController {

    ServiceRegistry<ConsulRegistration>serviceRegistry;

     public GatewayController(ServiceRegistry<ConsulRegistration> serviceRegistry) {
        this.serviceRegistry = serviceRegistry;
    }

     public void registerService() {
//        ConsulRegistration registration = new ConsulRegistration();
//        registration.setName("gateway-service");
//        registration.setPort(8080);
//        serviceRegistry.register(registration);
    }


}
