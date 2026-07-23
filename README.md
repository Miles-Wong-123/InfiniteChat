# InfiniteChat

InfiniteChat 是一个基于 Spring Boot、Spring Cloud Gateway 和 Nacos 的即时通信后端学习项目。

## 本地架构

Spring Boot 应用运行在宿主机，中间件由 Docker Compose 管理。应用统一通过 `localhost` 访问中间件。

| 服务 | 用途 | 本地地址 |
| --- | --- | --- |
| MySQL 8 | 用户数据持久化 | `localhost:3306` |
| Redis 7 | 后续缓存与会话能力 | `localhost:6379` |
| Nacos 2 | 服务注册与发现 | `localhost:8848` |
| MinIO | 文件上传与下载 | `localhost:9000` |
| MinIO 控制台 | 对象存储管理 | `localhost:9001` |
| 认证服务 | 用户注册与登录 | `localhost:8082` |
| 网关 | 统一 API 入口 | `localhost:10010` |

## 本地凭据

真实配置保存在 Git 忽略的 `.env` 中。当前本地中间件密码统一为 `mileswong123`：

| 中间件 | 用户名 | 密码 |
| --- | --- | --- |
| MySQL | `root` | `mileswong123` |
| Redis | 无 | `mileswong123` |
| MinIO | `infinitechat` | `mileswong123` |

该密码仅用于本地开发，不得用于生产环境。JWT 使用 `.env` 中独立生成的长随机密钥。

如需重新创建配置，可复制样例并填写本地值：

```bash
cp .env.example .env
```

## 启动中间件

在项目根目录执行：

```bash
docker compose config
docker compose up -d
docker compose ps
```

Compose 会创建以下容器：

- `infinite-chat-mysql`
- `infinite-chat-redis`
- `infinite-chat-nacos`
- `infinite-chat-minio`
- `infinite-chat-minio-init`，创建 Bucket 后正常退出

首次启动 MySQL 时会执行 `docker/mysql/init/001_schema.sql`，创建 `infiniteChat` 数据库和 `user` 表。MinIO 初始化任务会创建 `infinite-chat` Bucket。

## 启动应用

认证服务和网关运行在宿主机。每个终端都需要先加载 `.env`：

```bash
set -a
source .env
set +a
```

先启动认证服务：

```bash
mvn -f AuthenticationService/pom.xml spring-boot:run
```

再在另一个终端启动网关：

```bash
mvn -f GateWay/pom.xml spring-boot:run
```

Nacos 控制台地址为 `http://localhost:8848/nacos`，MinIO 控制台地址为 `http://localhost:9001`。

## 用户认证

项目仅保留手机号密码注册和登录，不再提供短信验证码功能。

通过网关注册用户：

```bash
curl -X POST http://localhost:10010/api/v1/user/register \
  -H 'Content-Type: application/json' \
  -d '{"phone":"13800138000","password":"123456"}'
```

通过网关登录：

```bash
curl -X POST http://localhost:10010/api/v1/user/login \
  -H 'Content-Type: application/json' \
  -d '{"phone":"13800138000","password":"123456"}'
```

以下旧接口已删除，访问时返回 `404`：

- `GET /api/v1/user/common/sms`
- `POST /api/v1/user/loginCode`

## 验证与测试

加载 `.env` 后运行完整测试：

```bash
set -a
source .env
set +a
mvn test
```

常用中间件检查：

```bash
docker compose ps
docker exec infinite-chat-redis redis-cli -a mileswong123 ping
curl http://localhost:8848/nacos/v1/console/health/readiness
curl http://localhost:9000/minio/health/live
```

## 停止中间件

停止并保留数据卷：

```bash
docker compose down
```

只有确定要删除本地 MySQL、Redis 和 MinIO 数据时才执行：

```bash
docker compose down -v
```
