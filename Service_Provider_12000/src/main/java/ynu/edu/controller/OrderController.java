package ynu.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ynu.edu.entity.Order;

@RestController
@RequestMapping("/order")
public class OrderController {

    @GetMapping("/getOrderById/{orderId}")
    public Order getOrderById(@PathVariable("orderId") Integer orderId) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setUserId(1);
        order.setProductName("笔记本电脑");
        order.setPrice(5999.0);
        return order;
    }
}
