# Community Group Buying (itxinfei-groupbuy)

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-groupbuy/badge/star.svg?theme=gvp" alt="star" /></a>
</p>

A Spring Cloud microservices project for community group buying. It covers the full flow: group leader opens a group → users place orders → the platform ships to the pickup point → users pick up goods.

[中文文档](README.md)

## Roles & Flow

- **Platform** — collects orders and drives the supply chain.
- **Group leader** — opens a group, shares deals, earns commission.
- **User** — places an order a day ahead and picks up at the leader's place.

## Architecture

Three layers: member front-end, group-leader front-end, and base support modules. Gateways, OpenFeign, Nacos handle routing, calls, and discovery.

## Tech Stack

Spring Boot, Spring Cloud (Gateway / OpenFeign / Alibaba Nacos), MyBatis-Plus, Redis, Redisson (distributed lock), RabbitMQ, ElasticSearch + Kibana, ThreadPoolExecutor, OSS, Knife4j (Swagger), Nginx, MySQL, WeChat Pay, WeChat Mini Program, Docker.

## Modules

Root parent `guigu-ssyx-parent` manages: `common` (utilities), `model` (entities), `service` (microservices), `service-client` (remote call wrappers), and RabbitMQ utilities.

## Quick Start

```bash
mvn clean install
# Start Nacos, then service-* microservices, then the gateway.
# Database scripts and front-end source are under docs/.
```

## License

Apache License 2.0. See [LICENSE](LICENSE).
