<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI GROUP BUY" width="100%"/></p>

<h1 align="center">ITXINFEI Group Buy · Community Group Buying Microservices</h1>

<p align="center">
  <b>Platform, group leaders and users in one flow: open a group → place orders → ship to the pickup point → collect goods</b><br/>
  5 backend modules, 365 Java files, 59 tables, 62 frontend pages; Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/app/"><b>🛒 User Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/leader/"><b>🧺 Leader Workbench Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-groupbuy.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/app/"><b>🛒 User Demo</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/leader/"><b>🧺 Leader Workbench Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-groupbuy" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-groupbuy/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy/members"><img src="https://gitee.com/itxinfei/itxinfei-groupbuy/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/spring-cloud-alibaba.svg" alt="Spring Cloud Alibaba 2025.1.0.0"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not call a real backend. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin demo account <code>admin / demo123456</code> is prefilled — just click login on each portal. A full backend deployment follows "Startup commands". GitHub Pages is the backup mirror.</sub></p>

---

Positioning: a community group-buying microservices project around three roles — platform, group leader and user — walking the full chain "leader opens a group → users order → platform ships to the pickup point → users collect goods".

### Pain points & solutions

| What you care about | How this solves it |
|---|---|
| Platform / leader / user flows are split apart | Three-layer architecture: member front-end, leader front-end, base support |
| Flash-sale and order concurrency cause overselling | Redisson distributed lock + RabbitMQ peak shaving + async thread pool |
| Slow product search on large data | ElasticSearch + Kibana full-text search and visual monitoring |
| Complex service calls and registry config | Spring Cloud Gateway + OpenFeign + Alibaba Nacos |
| Hand-written, misaligned API docs | Knife4j (Swagger) auto-generates API documentation |

## Project overview

### What is community group buying

Community group buying is an online-to-offline shopping behavior for residents in a real community: a regional, niche, localized and networked form of group buying. In short, it is a new-retail model that circulates fresh goods through the social relationship between communities and group leaders.

For example, **Meituan Select (美团优选)** built a nationwide logistics system of large warehouses, grid warehouses and offline service stores through self-build and franchising. **Duoduo Maicai (多多买菜)** is one of China's largest fresh e-commerce platforms, partnering with agricultural production areas across the country.

### Business flow

The model centers on three roles — platform, group leader and user:

1. The leader (a community mom, convenience-store owner, etc.) creates a group and posts discounted product links in advance for users to buy, earning commission from it.
2. Users place orders one day ahead.
3. After collecting orders, the platform mobilizes the supply chain and ships from the warehouse to the pickup point (the leader's home or convenience store).
4. Users go to the pickup point to collect their goods.

### Functional architecture

The functional architecture has three layers:

1. **Front-end member application layer** — the user shopping side
2. **Front-end group-leader application layer** — group creation, order and commission management
3. **Base module support layer** — common modules, model entities, microservices and remote-call clients

### Technical architecture

The backend is a Spring Cloud microservices architecture: Gateway as the entry, Nacos for registry/config, OpenFeign for service calls, Redis/Redisson for cache and distributed locks, RabbitMQ for async peak shaving, ElasticSearch + Kibana for search, OSS for file storage, and Knife4j for API docs. The admin console (`itxinfei-groupbuy-admin`) is Vue 3 + Element Plus; the leader/user mini-program (`itxinfei-groupbuy-tuan`) is a uni-app project.

### Core technologies

- **Spring Boot / Spring Cloud**: Gateway, OpenFeign, Alibaba Nacos and the rest of the cloud-native stack
- **MyBatis-Plus**: persistence framework
- **Redis / Redisson**: cache and in-memory data grid for distributed locks
- **RabbitMQ**: message middleware for async and peak shaving
- **ElasticSearch + Kibana**: full-text search and visual monitoring
- **ThreadPoolExecutor**: async operations for higher throughput
- **OSS**: file storage
- **Knife4j (Swagger)**: API documentation
- **Nginx**: load balancing
- **MySQL**: relational database
- **WeChat Pay / WeChat Mini Program**: payment and client
- **Docker / Dockerfile**: containerization

### Project modules

The final server-side architecture modules, with root parent `itxinfei-groupbuy-parent`:

- `itxinfei-groupbuy-common` — common parent module: `common-util` (core utilities), `service-util` (service utilities), `rabbit-util` (RabbitMQ utilities)
- `itxinfei-groupbuy-model` — entity classes
- `itxinfei-groupbuy-service` — system microservices
- `itxinfei-groupbuy-service-client` — remote-call encapsulation
- `itxinfei-groupbuy-service-gateway` — API gateway

Entities live in the `itxinfei-groupbuy-model` module, the database script is `数据库.sql` at the root, and the front-end sources are in the `itxinfei-groupbuy-admin` (console) and `itxinfei-groupbuy-tuan` (mini-program) directories.

## Key numbers

The figures below come from the core technology list and module structure; they are engineering structure statistics, not load-test results:

- **3 roles**: platform, group leader, user; **3 functional layers**: member / leader / base support
- **5 backend Maven modules**: common, model, service, service-client, gateway
- **365 Java files**, **59 CREATE TABLE statements** in `数据库.sql`, **62 Vue pages** across the admin and mini-program front-ends
- **15+ technology components**: Spring Boot / Cloud, MyBatis-Plus, Redis / Redisson, RabbitMQ, ElasticSearch, OSS, Knife4j, Nginx, WeChat Pay, Docker, etc.

## Startup commands

The backend is a multi-module Maven project (root parent `itxinfei-groupbuy-parent`); start in the order registry → gateway → microservices:

```bash
mvn clean install        # build all modules from the root
# Start Nacos, then service-* microservices, then the gateway.
# Database script: 数据库.sql at the root; front-ends: itxinfei-groupbuy-admin / itxinfei-groupbuy-tuan.
```

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow-screen adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow-screen adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login page" width="100%">
</div>

<p align="center"><sub>Admin console · Login page</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry page" width="100%">
</div>

<p align="center"><sub>Demo entry page (all mock data, not a production instance)</sub></p>

## Boundaries

- This is a community group-buying microservices project for learning / secondary development; the screenshots above are real captures from the bundled online demo.
- The online demo uses static mock data and does not connect to a real backend; no production-grade load testing or security audit has been done. Complete your own verification before connecting real payments.

## License

Licensed under the [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0); see [LICENSE](LICENSE).

## Contact

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei/itxinfei-groupbuy](https://gitee.com/itxinfei/itxinfei-groupbuy)
