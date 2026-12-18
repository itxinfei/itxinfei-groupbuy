# 心飞团购 · 运营后台前端

心飞团购（itxinfei-groupbuy）的管理后台前端，对接 `itxinfei-groupbuy-service-gateway` 网关提供的商品、活动、订单、团长等接口。

## 技术栈

Vue 3 + TypeScript + Vite + Element Plus，基于 vite 构建。

## 开发

```bash
npm install        # 安装依赖
npm run dev        # 本地开发（默认端口见 vite.config）
npm run build      # 类型检查 + 生产构建
npm run typecheck  # 仅类型检查
npm run preview    # 预览构建产物
```

## 质量检查

```bash
npm run ui:check    # 样式规范检查（按存量基线比较）
```

## License

本目录遵循 MIT 协议，见 [LICENSE](./LICENSE)；仓库整体见根目录 [LICENSE](../LICENSE)。
