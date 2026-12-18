<p align="center"><img src="docs/brand/banner.png" alt="心飞团购 · ITXINFEI GROUP BUY" width="100%"/></p>

<h1 align="center">心飞团购 · 社区团购微服务工程</h1>

<p align="center">
  <b>平台、团长、用户三角色协同，走通「团长开团 → 用户下单 → 平台发货到自提点 → 用户提货」的完整链路</b><br/>
  5 个后端模块、365 个 Java 文件、59 张表、62 个前端页面，Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/app/"><b>🛒 用户端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-groupbuy/demo/leader/"><b>🧺 团长工作台演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-groupbuy.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/app/"><b>🛒 用户端演示</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/leader/"><b>🧺 团长工作台演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-groupbuy" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-groupbuy/releases">版本发布</a>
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

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台演示账号 <code>admin / demo123456</code> 已预填，三端登录页直接点「登录」即可。完整后端需按「启动命令」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

定位：一套社区团购微服务工程，围绕平台、团长、用户三个角色，走通「团长开团 → 用户下单 → 平台发货到自提点 → 用户提货」的完整链路。

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 团长、用户、平台三方流程割裂 | 三层功能架构：前台会员 / 前台团长 / 基础支撑，各司其职 |
| 秒杀、下单并发高，库存超卖 | Redisson 分布式锁 + RabbitMQ 削峰 + 线程池异步 |
| 商品检索慢、数据量大 | ElasticSearch + Kibana 全文检索与可视化监控 |
| 服务间调用与注册配置复杂 | Spring Cloud Gateway + OpenFeign + Alibaba Nacos |
| 接口文档靠手写、对不齐 | Knife4j（Swagger）自动生成 API 文档 |

## 一 项目概述

### 1 项目介绍

社区团购是真实居住社区内居民团体的一种互联网线上线下购物消费行为，是依托真实社区的一种区域化、小众化、本地化、网络化的团购形式。简而言之，它是依托社区和团长社交关系实现生鲜商品流通的新零售模式。

比如：

**美团优选，**是美团旗下的一个社区团购平台，通过自建和加盟的方式，在全国建立了大仓、网格仓、线下服务门店的物流配送体系。美团优选卖的东西也特别的全，蔬菜、水果、肉类、蛋类，然后海鲜等等。

![image-20230322095158332](docs/00-尚上优选课件v1.1/images/image-20230322095158332.png)

**多多买菜，**它是拼多多旗下的产品，拼多多现在已经是全中国最大的生鲜电商了，它和全国超过一千个农产品产区达成合作。

![image-20230322095541897](docs/00-尚上优选课件v1.1/images/image-20230322095541897.png)



### 2 业务流程

从具体模式看，主要围绕平台、团长、用户三个角色展开：

1、团长（如社区宝妈、便利店老板等）创建一个群，提前发布优惠商品的链接供用户购买，团长从中抽取佣金；

2、用户提前一天下单；

3、平台在收集好订单之后，调动供应链，从仓库发货到自提点（团长家或者便利店）；

4、用户前往自提点提货

![image-20230307100451333](docs/00-尚上优选课件v1.1/images/001.png)



### 3 功能架构

**功能架构分为三层**

1、前台会员应用层

2、前台团长应用层

3、基础模块支撑层

![img](docs/00-尚上优选课件v1.1/images/002.png)



### 4 技术架构

![img](docs/00-尚上优选课件v1.1/images/003.png)



### 5 核心技术

SpringBoot：简化新Spring应用的初始搭建以及开发过程

SpringCloud：基于Spring Boot实现的云原生应用开发工具，SpringCloud使用的技术：（Spring Cloud Gateway、Spring Cloud OpenFeign、Spring Cloud Alibaba Nacos等）

MyBatis-Plus：持久层框架

Redis：缓存数据库

Redisson：基于redis的Java驻内存数据网格，实现分布式锁

RabbitMQ：消息中间件

ElasticSearch +Kibana: 全文检索服务器 +可视化数据监控

ThreadPoolExecutor：线程池来实现异步操作，提高效率

OSS：文件存储服务

Knife4j（Swagger）：Api接口文档工具

Nginx：负载均衡

MySQL：关系型数据库

微信支付

微信小程序

Docker：容器技术

DockerFile：管理Docker镜像命令文本



### 6 项目模块

最终服务器端架构模块

![image-20230427120227325](docs/00-尚上优选课件v1.1/images/image-20230427120227325.png)

guigu-ssyx-parent：父工程，根目录，管理子模块：

	common：公共类父模块

		common-util：核心工具类

		service-util：service模块工具类

		rabbit-util：RabbitMQ工具类

	model：实体类模块

	service：系统微服务模块

    service-client：系统远程调用封装模块



### 7 其他资源

实体类、数据库脚本、项目中使用的工具类、前端源码等都在资料文件夹中，实体类直接复制到model模块，后续不做说明。

## 关键数字

以下来自上文核心技术清单与模块结构，是工程结构统计，不是性能压测数据：

- **3 个角色**：平台、团长、用户；**3 层功能架构**：会员应用 / 团长应用 / 基础支撑
- **15+ 项技术组件**：Spring Boot / Cloud、MyBatis-Plus、Redis / Redisson、RabbitMQ、ElasticSearch、OSS、Knife4j、Nginx、微信支付、Docker 等
- **6 类父工程模块**：parent、common、model、service、service-client、rabbit-util 等

## 启动命令

后端为多模块 Maven 工程（父工程 `guigu-ssyx-parent`），按注册中心 → 网关 → 各微服务顺序启动：

```bash
mvn clean install        # 根目录构建所有模块
# 依次启动 Nacos → service-* 微服务 → 网关；前端与数据库脚本见 docs/ 资料目录
```

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">

<p align="center"><sub>以上截图取自在线演示环境（全假数据，非生产实例）</sub></p>
</div>

<p align="center"><sub>演示入口页</sub></p>

## 边界

- 这是社区团购微服务学习 / 二次开发工程，图片为课件中的业务流程图与架构图，非运行界面截图。
- 未附在线演示站，未做生产级压测与安全审计，接真实支付前请自行补齐验证。

## License

本项目基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，详见根目录 [LICENSE](LICENSE)。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞
- Gitee：[gitee.com/itxinfei/itxinfei-groupbuy](https://gitee.com/itxinfei/itxinfei-groupbuy)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-groupbuy.md)　|　[下载 Word 版](docs/paid/商业交付方案-groupbuy.docx)
- 咨询与报价：itxinfei@gmail.com
