# Backend User Service

一个基于 Spring Boot 3.5.4 和 gRPC 的用户服务后端应用，提供 HTTP REST API 和 gRPC 服务。

_注：后续会调整为更准确的描述_

## 📋 环境要求

- **JDK**: Java 21 (推荐使用 Amazon Corretto 21)
- **Maven**: 3.6+
- **操作系统**: macOS/Linux/Windows

## 🛠️ 技术栈

- **框架**: Spring Boot 3.5.4
- **协议**: HTTP REST + gRPC
- **序列化**: Protocol Buffers 3.21.12
- **gRPC**: 1.55.3
- **构建工具**: Maven
- **Java 版本**: 21

## 🏗️ 项目结构

```
src/
├── main/
│   ├── java/com/aipoweredbot/
│   │   ├── AppWebRunner.java          # Spring Boot主启动类
│   │   ├── AppGrpcRunner.java         # gRPC服务启动器
│   │   ├── UserController.java        # HTTP REST API控制器
│   │   └── UserServiceGrpcImpl.java   # gRPC服务实现
│   ├── proto/
│   │   ├── common.proto               # 通用协议定义
│   │   └── user.proto                 # 用户相关协议定义
│   └── resources/
│       └── application.yml            # 应用配置文件
```

## ⚙️ 配置

### 端口配置

- **HTTP 服务**: 7001
- **gRPC 服务**: 8001

配置文件位置: `src/main/resources/application.yml`

```yaml
server:
  port: 7001 # HTTP 端口

grpc:
  port: 8001 # gRPC 端口
```

## 🚀 快速开始

### 1. 环境准备

确保已安装 Java 21:

```bash
java -version
# 应该显示 openjdk version "21.x.x"
```

如果没有 Java 21，请安装 Amazon Corretto 21:

```bash
# macOS (使用Homebrew)
brew install --cask corretto21

# 或者从官网下载: https://aws.amazon.com/corretto/
```

### 2. 编译项目

```bash
# 编译项目
mvn clean compile
```

### 3. 启动服务

```bash
# 启动Spring Boot应用
mvn spring-boot:run
```

服务启动后，您将看到类似输出:

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.5.4)

gRPC Server started, listening on port 8001
```

## 📡 API 接口

### HTTP REST API

#### 测试接口

```bash
# 健康检查
curl http://localhost:7001/api/users/hello
```

#### 用户登录

```bash
curl -X POST http://localhost:7001/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"test"}'
```

响应示例:

```json
{
  "code": "SUCCESS",
  "message": "",
  "data": {
    "@type": "type.googleapis.com/com.aipoweredbot.api.UserInfo",
    "id": 1,
    "name": "testuser1",
    "email": "",
    "active": true
  }
}
```

### gRPC 服务

gRPC 服务运行在端口 8001，支持以下服务:

- 用户相关操作
- 基于 Protocol Buffers 的高效通信

## 🐳 Docker 支持

项目包含 Dockerfile，支持容器化部署:

```bash
# 构建Docker镜像
docker build -t backend-user-service .

# 运行容器
docker run -p 7001:7001 -p 8001:8001 backend-user-service
```

## 🔧 开发指南

### 添加新的 API 端点

1. 在`UserController.java`中添加新的 REST 端点
2. 在相应的`.proto`文件中定义 gRPC 服务
3. 重新编译 protobuf 文件: `mvn protobuf:compile`
4. 实现 gRPC 服务方法

### 修改配置

编辑`src/main/resources/application.yml`文件来修改端口或其他配置。

## 🧪 测试

```bash
# 运行测试
mvn test

# 测试HTTP接口
curl http://localhost:7001/api/users/hello

# 测试gRPC服务 (需要gRPC客户端工具)
```

## 📝 日志

应用使用 Logback 进行日志记录，日志级别可在`application.yml`中配置。

## 🆘 故障排除

### 常见问题

1. **Java 版本错误**

   ```
   Error: invalid target release: 17
   ```

   解决: 确保使用 Java 21，设置正确的 JAVA_HOME 环境变量

2. **端口被占用**

   ```
   Port 7001 was already in use
   ```

   解决: 更改`application.yml`中的端口配置或停止占用端口的进程

3. **gRPC 服务启动失败**
   检查端口 8001 是否被占用，确保防火墙允许该端口

---

**注意**: 这是一个开发版本，请在生产环境中使用前进行充分测试。
