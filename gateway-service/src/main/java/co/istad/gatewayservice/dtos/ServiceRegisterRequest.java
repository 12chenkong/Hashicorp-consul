package co.istad.gatewayservice.dtos;

import lombok.Builder;

import java.util.List;
import java.util.Map;

@Builder
public record ServiceRegisterRequest(
         String serviceName,
         String serviceId,
         String host,
         Integer port,
         List<String> tags,
         String healthCheckPath,
         Map<String, String> metadata

) {
}
