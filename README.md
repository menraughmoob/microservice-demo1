# microservice-demo1

Spring Cloud 微服务实验项目：基于 Eureka 的服务注册与发现。

## 技术栈

- Spring Boot 4.0.3
- Spring Cloud 2025.1.1（Moorgate）
- Netflix Eureka
- JDK 17

## 项目结构

```
Demo1
├── Eureka_Server_8761          # 注册中心节点1（8761）
├── Eureka_Server_8762          # 注册中心节点2（8762，集群）
├── Service_Provider_11000      # 用户服务 provider-service（11000）
├── Service_Provider_12000      # 订单服务 order-service（12000）
├── Service_Consumer_16000      # 购物车消费者 consumer-service（16000）
├── Service_Consumer_17000      # 订单详情消费者 order-consumer-service（17000）
└── Service_Entity              # 公共实体类
```

## 启动顺序

1. `EurekaServer8761Application`
2. `EurekaServer8762Application`
3. `ProviderApplication11000`
4. `ProviderApplication12000`
5. `ConsumerApplication16000`
6. `ConsumerApplication17000`

## 验证地址

| 说明 | 地址 |
|------|------|
| Eureka 控制台 | http://localhost:8761 |
| 购物车接口 | http://localhost:16000/cart/getCartById/1 |
| 订单详情接口 | http://localhost:17000/orderDetail/getOrderDetail/1 |

## 实验内容

- Maven 父工程统一管理依赖版本
- Eureka 注册中心及双节点集群
- 多组 Provider / Consumer 服务注册
- 通过服务注册中心完成远程服务发现与调用
