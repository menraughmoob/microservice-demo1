package ynu.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ynu.edu.client.DiscoveryRestClient;
import ynu.edu.entity.Order;
import ynu.edu.entity.User;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orderDetail")
public class OrderDetailController {

    private final DiscoveryRestClient discoveryRestClient;

    public OrderDetailController(DiscoveryRestClient discoveryRestClient) {
        this.discoveryRestClient = discoveryRestClient;
    }

    @GetMapping("/getOrderDetail/{orderId}")
    public Map<String, Object> getOrderDetail(@PathVariable("orderId") Integer orderId) {
        Order order = discoveryRestClient.get(
                "order-service", "/order/getOrderById/" + orderId, Order.class);
        User user = discoveryRestClient.get(
                "provider-service", "/user/getUserById/" + order.getUserId(), User.class);

        Map<String, Object> detail = new HashMap<>();
        detail.put("order", order);
        detail.put("user", user);
        return detail;
    }
}
