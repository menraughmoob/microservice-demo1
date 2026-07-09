package ynu.edu.client;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class DiscoveryRestClient {

    private static final Map<String, String> LOCAL_FALLBACK = Map.of(
            "provider-service", "http://localhost:11000",
            "order-service", "http://localhost:12000"
    );

    private final DiscoveryClient discoveryClient;
    private final RestTemplate restTemplate;

    public DiscoveryRestClient(DiscoveryClient discoveryClient, RestTemplate restTemplate) {
        this.discoveryClient = discoveryClient;
        this.restTemplate = restTemplate;
    }

    public <T> T get(String serviceId, String path, Class<T> responseType) {
        String url = resolveBaseUrl(serviceId) + path;
        return restTemplate.getForObject(url, responseType);
    }

    private String resolveBaseUrl(String serviceId) {
        Set<String> candidates = new LinkedHashSet<>();
        candidates.add(serviceId);
        candidates.add(serviceId.toLowerCase());
        candidates.add(serviceId.toUpperCase());

        for (String candidate : candidates) {
            List<ServiceInstance> instances = discoveryClient.getInstances(candidate);
            if (!instances.isEmpty()) {
                return instances.get(0).getUri().toString();
            }
        }

        String fallback = LOCAL_FALLBACK.get(serviceId.toLowerCase());
        if (fallback != null) {
            return fallback;
        }

        throw new IllegalStateException(
                "Eureka 中未发现服务 [" + serviceId + "]，当前已注册: " + discoveryClient.getServices()
                        + "。请重启 Provider 并确认 Eureka 控制台中显示为 UP");
    }
}
