<p align="center"><img src="docs/brand/banner.png" alt="心飞团购 · ITXINFEI GROUP BUY" width="100%"/></p>

<h1 align="center">心飞团购</h1>

<p align="center">
  <b>平台 / 团长 / 用户三角色协同的社区团购微服务工程，走通「团长开团 → 用户下单 → 平台发货到自提点 → 用户提货」链路</b><br/>
  5 个一级 Maven 模块（含 10 个业务微服务 + 1 个网关）+ 运营后台 Vue3 工程 + 团长端 uni-app 工程，Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-groupbuy.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/app/"><b>🛒 用户端演示</b></a> ·
  <a href="https://itxinfei-groupbuy.pages.dev/demo/leader/"><b>🧺 团长工作台演示</b></a>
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

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台演示账号 <code>admin / demo123456</code> 已预填，三端登录页直接点「登录」即可。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

社区团购围绕平台、团长、用户三个角色展开：团长建群发布商品，用户提前下单，平台汇总订单后从仓库发货到自提点，用户到点提货。三方流程如果堆在一个单体工程里，秒杀并发、库存一致性和多端鉴权都会互相牵连。这套工程按业务域拆成微服务，并配运营后台与团长端两个前端。

| 你关心的事 | 心飞团购怎么处理 |
| --- | --- |
| 团长、用户、平台三方流程割裂 | 按业务域拆成用户、商品、购物车、订单、支付、活动、首页、搜索、系统、权限 10 个服务，网关统一入口 |
| 秒杀 / 下单并发高，库存容易超卖 | Redisson 分布式锁 + RabbitMQ 削峰 + 线程池异步，库存扣减走分布式锁与消息解耦 |
| 商品检索慢、数据量大 | 独立 search 服务接入 Elasticsearch，承载商品全文检索 |
| 服务间调用与注册配置复杂 | Spring Cloud Gateway + OpenFeign + Alibaba Nacos，网关按路径路由到各服务 |
| 后台与团长端缺可用界面 | `itxinfei-groupbuy-admin`（Vue3 + Element Plus 运营后台）与 `itxinfei-groupbuy-tuan`（uni-app + uView 团长端）两个前端工程 |
| 想先看三端界面又不想起后端 | `docs/demo/` 三端静态 mock（运营后台 / 用户端 / 团长工作台），访问码 `itxinfei` |

---

## 三条主线

```text
交易主线    团长开团 / 活动 → 用户端下单（cart）→ order 订单 → payment 支付 → 平台发货到自提点 → 用户提货

商品主线    product 商品 / 库存 → search 检索（Elasticsearch）→ home 首页聚合 → activity 活动 / 秒杀

治理主线    gateway(8201) 路由鉴权 → Nacos 注册配置 → OpenFeign 互调 → MySQL / Redis / RabbitMQ / Elasticsearch
```

以上是模块职责与调用关系的梳理。分布式锁、消息削峰、ES 检索、支付与微信小程序等运行时行为未在完整中间件环境验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| 一级 Maven 模块 | **5 个** | 根 `pom.xml` 聚合 common / model / service / service-client / service-gateway（2026-12-19 实测） |
| 可启动微服务 | **11 个** | service 下 10 个业务服务 + 独立 gateway，端口 8201–8211 |
| Java 源文件 | **257 个** | 不含 `target/`，2026-12-19 实测 |
| Controller | **24 个** | 均在 service 各业务模块 |
| Mapper 接口 | **25 个** | 分布在各业务服务持久层 |
| 数据库脚本 | **59 张表 / 44 条 INSERT** | 根目录 `数据库.sql`（0.76MB，2026-12-19 实测） |
| 前端工程 | **2 个** | 运营后台 admin（Vue3，44 个 `.vue`）+ 团长端 tuan（uni-app Vue2，18 个 `.vue`） |
| 在线演示端 | **3 个** | 运营后台 / 用户端 / 团长工作台，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · SCA 2025.1.0.0 · MyBatis-Plus 3.5.18.1 |
| 构建验证 | **compile 通过** | 2026-12-19 本机 `mvn -DskipTests compile` EXIT=0 |

<sub>数字来自仓库源码结构、SQL 脚本与本机构建统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **按业务域拆服务** | 用户、商品、购物车、订单、支付、活动、首页、搜索、系统、权限各自成服务，独立构建，网关统一路由 |
| **高并发有对应方案** | Redisson 分布式锁防超卖，RabbitMQ 异步削峰，线程池处理耗时任务，订单 / 购物车 / 支付 / 商品 / 搜索服务均有消息配置 |
| **检索独立成服务** | search 服务接入 Elasticsearch，商品检索与业务库解耦 |
| **网关统一入口** | `service-gateway`（8201）配置 11 条 `lb://` 路由，按 `/*/xxx/**` 路径转发到对应服务 |
| **前后端工程齐全** | 运营后台 Vue3 + Element Plus + Pinia，团长端 uni-app + uView + Vuex，覆盖平台与团长两类角色 |
| **自带建库脚本** | 根目录 `数据库.sql` 含 59 张表与 44 条初始化数据，可直接导入 MySQL 起步 |
| **附带三端可点演示** | `docs/demo/` 静态站覆盖运营后台、用户端、团长工作台，不起后端就能看界面原型 |

<details>
<summary>展开：微服务与前端模块明细</summary>

### 11 个可启动服务（端口为 application-dev.yml 实测）

| 服务 | 端口 | 职责 |
| --- | --- | --- |
| `service-gateway` | 8201 | Spring Cloud Gateway，11 条 `lb://` 路由与入口鉴权 |
| `service-sys` | 8202 | 系统管理 |
| `service-product` | 8203 | 商品 / 库存，含 OSS 配置占位 |
| `service-search` | 8204 | 商品检索（Elasticsearch） |
| `service-activity` | 8205 | 活动 / 秒杀 |
| `service-user` | 8206 | 用户与会员 |
| `service-home` | 8207 | 首页聚合 |
| `service-cart` | 8208 | 购物车（RabbitMQ） |
| `service-order` | 8209 | 订单（RabbitMQ） |
| `service-payment` | 8210 | 支付（RabbitMQ） |
| `service-acl` | 8211 | 权限 / 访问控制 |

### 共享模块与前端

- `itxinfei-groupbuy-common`：公共工具与基础能力。
- `itxinfei-groupbuy-model`：实体、DTO 与数据模型。
- `itxinfei-groupbuy-service-client`：服务间 Feign 调用封装。
- `itxinfei-groupbuy-admin`：运营后台（Vue 3.5 + Vite 8 + Element Plus 2.14.9 + Pinia 4.1.0 + Vue Router 5.6 + Axios），`npm run dev` 启动、`npm run build` 类型检查后打包。
- `itxinfei-groupbuy-tuan`：团长端（uni-app Vue2 + uView UI 1.8 + Vuex 3 + dayjs），HBuilderX 工程，`manifest.json` 含微信小程序 appid 占位。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；真实订单、库存与支付数据需服务部署后替换。用户端与团长端暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 经营指标与订单入口（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台窄屏适配" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 1024 窄屏</b> · 指标卡片重排</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="运营后台登录页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 登录页</b> · 演示账号预填，仅静态校验</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>演示入口页</b> · 运营 / 用户 / 团长三端卡片</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-groupbuy.pages.dev/demo/)。

---

## 架构

```text
接入层   运营后台 admin（Vue3）· 用户端 H5 / 小程序 · 团长端 tuan（uni-app）
网关层   service-gateway（8201，Spring Cloud Gateway + lb:// 路由）
业务层   service 下 10 个微服务：sys/product/search/activity/user/home/cart/order/payment/acl
支撑层   service-client（Feign）· model · common
数据层   MySQL（59 张表）· Redis（Redisson 分布式锁）· RabbitMQ（削峰异步）· Elasticsearch（检索）· OSS（商品图片）
```

<p align="center"><img src="docs/groupbuy-architecture.svg" alt="心飞团购分层架构" width="92%"/></p>

<details>
<summary>展开：配置现状与中间件口径</summary>

- 各服务 `application.yml` 指定 `spring.application.name` 与 `active: dev`，`application-dev.yml` 配置端口（8201–8211）、MySQL、Redis（6379）；cart / order / payment / product / search 另含 RabbitMQ（5672，guest）配置。
- product 服务含阿里云 OSS 配置占位（`bucketname: YOUR_OSS_BUCKET`），真实图片存储需替换为实际 Bucket 与凭据。
- 网关 `service-gateway` 开启 `discovery.locator.enabled`，并显式配置 11 条 `lb://service-*` 路由，路径形如 `/*/order/**`。
- 架构图中「Redisson 分布式锁防超卖」「RabbitMQ 削峰」「ElasticSearch 检索」为代码与配置中存在的集成点，但其并发、消息与检索效果未在完整中间件环境压测验证。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 |
| 持久 | MyBatis-Plus 3.5.18.1（spring-boot4-starter）· MySQL 驱动（版本由 Boot BOM 管理） |
| 数据 | MySQL · Redis（Redisson 分布式锁）· RabbitMQ（AMQP）· Elasticsearch（search 服务）· 阿里云 OSS 3.9.1 |
| 治理 | Nacos 注册发现 · Spring Cloud Gateway · OpenFeign（service-client）· Sentinel（依赖中存在） |
| 工具 | fastjson 2.0.66 · Lombok · Hutool 等（以各模块 pom 为准） |
| 运营前端 | Vue 3.5 · Vite 8 · TypeScript · Element Plus 2.14.9 · Pinia 4.1.0 · Vue Router 5.6 · Axios（`itxinfei-groupbuy-admin`） |
| 团长前端 | uni-app（Vue 2）· uView UI 1.8 · Vuex 3 · dayjs（`itxinfei-groupbuy-tuan`，HBuilderX 工程） |
| 构建与 CI | Maven 多模块（根 POM 聚合 5 模块，service 嵌套聚合 10 服务）；`.github/workflows/` 仅有官网 Pages 部署 workflow，后端编译需本地执行 |

<sub>版本取自根 `pom.xml`、各模块 `pom.xml` 与前端 `package.json` 实测（2026-12-19）；Nacos、MySQL、Redis、RabbitMQ、Elasticsearch 等运行版本以部署手册与现场环境为准。</sub>

---

## 启动

**前置中间件**：JDK 25、Maven 3.9+、MySQL、Redis、Nacos；cart / order / payment / product / search 还需 RabbitMQ，search 需 Elasticsearch，product 图片上传需阿里云 OSS（可先不启用）。运营后台前端需 Node 20+（工程 `engines.node >=20`，建议与心飞基线一致使用 Node 24.16.0；该仓 `.nvmrc` 暂为空）。

**第 1 步：初始化数据库。**

```bash
# 根目录自带建库脚本（59 张表 + 44 条初始化数据），先建库再导入
mysql -h127.0.0.1 -uroot -p < 数据库.sql
```

**第 2 步：构建后端。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-groupbuy.git
cd itxinfei-groupbuy
mvn -DskipTests clean install
```

根 POM 聚合 5 个一级模块，`itxinfei-groupbuy-service` 下再聚合 10 个业务服务；2026-12-19 本机 `mvn -DskipTests compile` 通过。

**第 3 步：按依赖顺序启动。**

```bash
# 先启动 Nacos、MySQL、Redis、RabbitMQ、Elasticsearch，再启动：
# 1) 各业务服务（端口 8202-8211），例如：
mvn -pl itxinfei-groupbuy-service/itxinfei-groupbuy-service-order -am spring-boot:run
# 2) 网关（8201）
mvn -pl itxinfei-groupbuy-service-gateway -am spring-boot:run
```

> 11 个服务均有独立启动类（`Service*Application`），也可在 IDE 中逐个运行；`service-*` 子模块的可执行打包插件配置以各模块 pom 为准，推荐用 `spring-boot:run` 或 IDE 启动。

**第 4 步：启动运营后台前端。**

```bash
cd itxinfei-groupbuy-admin
npm install
npm run dev        # Vite 开发服务器；npm run build 先 vue-tsc 类型检查再打包
```

团长端 `itxinfei-groupbuy-tuan` 为 uni-app（Vue2）工程，用 HBuilderX 打开 `manifest.json` 所在目录运行到微信小程序 / H5；`manifest.json` 中微信 appid 为占位 `YOUR_WX_APPID`，发布前替换。

**配置替换提醒：**

- 各服务 `application-dev.yml` 中 MySQL / Redis / RabbitMQ 地址与口令为开发默认值，部署必须替换；Nacos 地址与命名空间通过 `bootstrap.yml` / 环境变量注入。
- product 服务 OSS `bucketname` 与阿里云凭据为占位，真实上传需配置。
- 开发默认口令与 `localhost / 127.0.0.1` 地址不得直接用于生产。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-groupbuy.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；运营后台演示账号 `admin / demo123456` 已预填，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml`、`application-dev.yml`、`vite`/`package.json` 与启动类整理；分布式锁、消息、检索、支付与小程序等集成点未在完整中间件环境跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 用户端 / 团长工作台） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/groupbuy-architecture.svg`](docs/groupbuy-architecture.svg) |
| 数据库建库脚本 | [`数据库.sql`](数据库.sql)（59 张表 + 初始化数据） |
| 运营后台前端 | [`itxinfei-groupbuy-admin/`](itxinfei-groupbuy-admin/) |
| 团长端前端（uni-app） | [`itxinfei-groupbuy-tuan/`](itxinfei-groupbuy-tuan/) |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-groupbuy.md`](docs/paid/商业交付方案-groupbuy.md)　|　[Word 版](docs/paid/商业交付方案-groupbuy.docx) |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |

---

## 上游来源与归属

本项目并非从零原创，包含第三方 / 公开项目成分（依据本地提交记录、包结构与代码特征核对）：

- **尚上优选**：运营后台与业务代码的上游项目，原始身份与许可待核实。
- **子目录许可边界**：`itxinfei-groupbuy-admin/` 为 MIT，该子目录不适用根 LICENSE 的 Apache-2.0，边界以该目录内 LICENSE 为准。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **演示站是静态 mock，不是可运行后端**：`docs/demo/` 三端数据全为前端假数据，不连 8201–8211 微服务，不能验证下单、库存扣减、支付、消息与检索逻辑。
- **微服务集成点未完整验证**：Redisson 分布式锁防超卖、RabbitMQ 削峰、Elasticsearch 检索、Sentinel 限流、OSS 图片存储等在代码与配置中存在，但未在完整中间件环境做并发、消息与检索的运行时验证；支付与微信小程序支付在后端 pom 中未检出对应 SDK，真实支付需自行接入。
- **数据库脚本需核对版本**：根目录 `数据库.sql` 含 59 张表与 44 条 INSERT（0.76MB），但表结构与当前 11 个服务实体 / Mapper 是否完全一致需在导入后核对，仓库未提供增量迁移脚本。
- **前端工程形态不同**：`itxinfei-groupbuy-admin` 是 Vue3 + Vite 工程（`engines.node >=20`，`.nvmrc` 暂为空）；`itxinfei-groupbuy-tuan` 是 uni-app Vue2 + uView 工程，需用 HBuilderX 运行，`manifest.json` 微信 appid 为占位。
- **配置默认指向开发环境**：`application-dev.yml` 中 MySQL / Redis / RabbitMQ 口令与 `localhost` 地址、OSS 占位 Bucket 不得直接用于生产；Nacos 配置与命名空间需自行准备。
- **无容器编排文件**：仓库未提供 Dockerfile 或 docker-compose（2026-12-19 实测），旧版资料中「Docker 部署」的描述不适用于当前仓库。
- **无压测报告与安全审计**：关键数字是源码结构、SQL 脚本与本机编译统计，不是性能或生产数据；项目用于学习与二次开发参考，接真实支付与小程序前请自行完成容量、安全、密钥与备份评估。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-groupbuy.md)　|　[下载 Word 版](docs/paid/商业交付方案-groupbuy.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：开源版提供 11 个微服务骨架、两个前端工程与建库脚本，但高并发、支付、小程序与一键部署仍需补齐验证。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 业务后端 | 11 个微服务骨架 + 建库 SQL | 下单 / 库存 / 支付 / 履约 / 团长佣金按真实流程跑通并出验证记录 |
| 前端 | Vue3 运营后台 + uni-app 团长端源码 | 运营后台、用户端 H5 / 小程序、团长端按品牌与业务交付 |
| 中间件 | 代码与配置中的 Redis / RabbitMQ / ES / OSS 集成点 | Nacos / MySQL / Redis / RabbitMQ / ES 编排部署与参数调优 |
| 高并发 | Redisson 锁与消息削峰代码 | 压测、超卖与消息可靠性验证、慢查询与索引基线 |
| 支付与小程序 | 未含真实支付 SDK | 微信支付 / 小程序 / 公众号接入与联调 |
| 业务改造 | 自己改 | 团长分佣、自提点、网格仓、活动秒杀按实际重做 |

常见合作方式：私有化部署、按业务流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「团购 商业咨询」，说清团长规模、自提点数量与上线时间，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-groupbuy` 获取演示入口与资料）
- Gitee：[gitee.com/itxinfei/itxinfei-groupbuy](https://gitee.com/itxinfei/itxinfei-groupbuy)
- GitHub：[github.com/itxinfei/itxinfei-groupbuy](https://github.com/itxinfei/itxinfei-groupbuy)

---

## FAQ

**演示里的下单和团长佣金是真的吗？**
不是。`docs/demo/` 是纯前端静态 mock，数据写死在页面里，不连 8201–8211 微服务，只用于展示界面与交互原型。

**11 个服务分别是什么？**
网关 `service-gateway`（8201）加 sys / product / search / activity / user / home / cart / order / payment / acl 十个业务服务（8202–8211），按业务域拆分，经 Nacos 注册、OpenFeign 互调。

**数据库脚本在哪？**
根目录 `数据库.sql`，含 59 张表与 44 条初始化数据（约 0.76MB），可直接导入 MySQL；导入后建议与当前实体 / Mapper 核对字段差异。

**团长端为什么是 uni-app 工程？**
`itxinfei-groupbuy-tuan` 基于 uni-app Vue2 + uView UI，可用 HBuilderX 运行到微信小程序或 H5；运营后台 `itxinfei-groupbuy-admin` 则是 Vue3 + Vite 的 Web 工程，两者技术栈不同。

**演示环境怎么进？**
入口 `https://itxinfei-groupbuy.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；运营后台账号 `admin / demo123456` 已预填，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在仓库根目录执行 `mvn -DskipTests clean package`，运营后台改动在 `itxinfei-groupbuy-admin` 执行 `npm run build`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞团购 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>