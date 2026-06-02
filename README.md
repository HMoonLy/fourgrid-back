# Fourgrid Backend

Fourgrid Backend 是基于 Spring Boot、MyBatis、MySQL 和 Redis 的后端服务，提供微信登录、用户信息、作品、滤镜和贴纸相关接口。

## 环境要求

- JDK 17
- MySQL 8.x
- Redis 6.x 或以上
- Maven Wrapper（项目已包含 `mvnw` / `mvnw.cmd`）

## 配置

敏感信息不要写入仓库。项目通过环境变量读取数据库、微信小程序和 JWT 配置，默认配置位于 `src/main/resources/application.yml`。

| 变量名 | 说明 |
| --- | --- |
| `FOURGRID_DB_URL` | MySQL JDBC 地址 |
| `FOURGRID_DB_USERNAME` | MySQL 用户名 |
| `FOURGRID_DB_PASSWORD` | MySQL 密码 |
| `FOURGRID_REDIS_HOST` | Redis 主机 |
| `FOURGRID_REDIS_PORT` | Redis 端口 |
| `WECHAT_APPID` | 微信小程序 AppID |
| `WECHAT_SECRET` | 微信小程序 Secret |
| `JWT_SECRET` | JWT 签名密钥 |
| `JWT_EXPIRATION` | JWT 过期时间，单位毫秒 |

可以参考 `.env.example` 准备本地环境变量。普通 PowerShell 启动示例：

```powershell
$env:FOURGRID_DB_PASSWORD="your-db-password"
$env:WECHAT_APPID="your-wechat-appid"
$env:WECHAT_SECRET="your-wechat-secret"
$env:JWT_SECRET="your-long-random-jwt-secret"
.\mvnw.cmd spring-boot:run
```

本机开发也可以使用不会提交到 Git、也不会被 Maven 打包进 jar 的 `config/application-local.yml`。Windows 下直接运行：

```powershell
.\start-local.cmd
```

或者手动启用 `local` profile：

```powershell
$env:SPRING_PROFILES_ACTIVE="local"
.\mvnw.cmd spring-boot:run
```

`config/application-local.yml` 已在 `.gitignore` 中忽略，适合保存你自己机器上的真实数据库密码、微信配置和 JWT 密钥。

## 数据库初始化

建库后执行：

```sql
CREATE DATABASE fourgrid DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

表结构脚本位于 `src/main/resources/schema.sql`。

## 常用命令

```powershell
.\mvnw.cmd -DskipTests package
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

## 项目结构

```text
src/main/java/com/fourgrid
  config/       Spring 配置
  controller/   HTTP 接口
  dto/          请求和响应对象
  entity/       数据实体
  mapper/       MyBatis Mapper
  service/      业务接口和实现

src/main/resources
  application.yml  应用配置，使用环境变量注入敏感信息
  schema.sql       数据库表结构
```

## 上传 GitHub 前检查

- 不提交 `.env`、`application-local.yml` 或任何真实密钥文件。
- 如果真实微信 Secret 或数据库密码曾经暴露给他人，上传前应先在对应平台更换。
- 首次上传可以执行 `git init`、`git add .`、`git commit -m "Initial commit"` 后再关联 GitHub 远程仓库。
