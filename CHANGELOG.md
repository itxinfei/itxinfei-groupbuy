# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: commons-lang3对齐3.21.0与jjwt0.13.0
- fix(groupbuy): 微信商户 API 密钥改为环境变量注入，移除仓库内明文
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- chore: 清理编译不过的遗留演示类
- chore: 清理失效的代码生成器遗留测试源文件
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- chore: 前端依赖去 ^/~，钉精确版本
- chore: 补 .nvmrc，固定 Node 24.16.0
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - feat(analytics): 官网接入 Web Analytics 并同步模块品牌名 itxinfei-groupbuy - refactor(itxinfei-groupbuy): 去第三方血统并品牌化为 itxinfei（代码标识/署名/资产） - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18） - docs: 增加商业交付方案（在线可读版 + Word 版）并补 README 入口 - chore: 根 artifactId 对齐目录名（groupbuy） - feat: 引入 ui-kit 规范资产 - docs(readme): 统一心飞团购首屏模板与中英对称版，新增 banner 与本地徽章
