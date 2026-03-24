package co.istad.account;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;


@RestController
@RequiredArgsConstructor
@Slf4j
public class AccountController {

   private final DiscoveryClient discoveryClient;
   private final LoadBalancerClient loadBalancerClient;
   private final RestTemplate restTemplate=new RestTemplate();

   @GetMapping("/account/info")
    public String getCustomerInfo() {

       ServiceInstance serviceInstance=loadBalancerClient.choose("customer-service");
         String url=serviceInstance.getUri().toString()+"/customer/info";
        String host= serviceInstance.getHost();
       String instanceId=  serviceInstance.getInstanceId();
       Map<String,String> metadata= serviceInstance.getMetadata();
       String schem=serviceInstance.getScheme();
            log.info("Requesting URL: {}", url);
            log.info("Host: {}, Instance ID: {}, Metadata: {}, Scheme: {}", host, instanceId, metadata, schem);
        return null;
    }

    @GetMapping
    public String hello(){
       return "Hello from account-service";
    }





}
