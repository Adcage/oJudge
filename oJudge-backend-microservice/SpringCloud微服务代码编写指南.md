# SpringCloud 微服务代码编写指南

> 基于 oJudge 项目的代码风格和架构分析

## 一、项目整体架构

### 1.1 模块划分原则

项目采用多模块Maven结构，遵循**职责分离**和**模块复用**原则：

```
oJudge-backend-microservice/          # 父模块
├── oJudge-backend-common/            # 公共模块（工具类、异常处理、通用配置）
├── oJudge-backend-model/             # 数据模型模块（实体类、DTO、VO、枚举）
├── oJudge-backend-service-client/    # 服务调用客户端（Feign接口定义）
├── oJudge-backend-gateway/           # 网关服务
├── oJudge-backend-user-service/      # 用户微服务
├── oJudge-backend-question-service/  # 题目微服务
└── oJudge-backend-judge-service/     # 判题微服务
```

### 1.2 模块依赖关系

```
业务服务 → service-client → model → common
gateway → model → common
```

**核心原则**：
- `common` 和 `model` 不依赖任何业务模块
- 业务服务通过 `service-client` 进行服务间调用
- 所有模块继承父 `pom.xml` 统一管理依赖版本

---

## 二、技术栈规范

### 2.1 核心技术选型

```xml
<!-- 版本管理 -->
<java.version>1.8</java.version>
<spring-boot.version>2.6.13</spring-boot.version>
<spring-cloud-alibaba.version>2021.0.5.0</spring-cloud-alibaba.version>

<!-- 核心依赖 -->
- Spring Boot 2.6.13
- Spring Cloud 2021.0.5
- Spring Cloud Alibaba 2021.0.5.0
- Nacos（服务注册与发现）
- Sentinel（流量控制、熔断降级）
- Gateway（网关路由）
- OpenFeign（服务调用）
- MyBatis-Plus 3.5.2（持久层）
- Redis（缓存、Session共享）
- Lombok 1.18.30（代码简化）
- Hutool 5.8.8（工具类库）
```

### 2.2 依赖管理规范

**父 pom.xml 配置要点**：

```xml
<!-- 1. 使用 dependencyManagement 统一版本 -->
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>${spring-boot.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<!-- 2. 公共依赖在父 pom 中声明 -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>
```

**子模块 pom.xml 规范**：

```xml
<!-- 1. 继承父模块 -->
<parent>
    <groupId>com.adcage</groupId>
    <artifactId>oJudge-backend-microservice</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</parent>

<!-- 2. 引入项目内模块依赖 -->
<dependency>
    <groupId>com.adcage</groupId>
    <artifactId>oJudge-backend-common</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

---

## 三、代码分层架构

### 3.1 标准分层结构

每个业务服务遵循以下分层：

```
src/main/java/com/adcage/ojudge{service}/
├── controller/              # 控制层
│   ├── UserController.java       # 对外API
│   └── inner/                     # 内部服务调用
│       └── UserInnerController.java
├── service/                 # 服务层
│   ├── UserService.java           # 接口定义
│   └── impl/
│       └── UserServiceImpl.java   # 实现类
├── mapper/                  # 数据访问层
│   └── UserMapper.java
├── config/                  # 配置类
│   └── MyBatisPlusConfig.java
└── {Service}Application.java      # 启动类
```

### 3.2 各层职责

| 层级 | 职责 | 规范 |
|------|------|------|
| **Controller** | 接收请求、参数校验、调用Service、返回响应 | 不包含业务逻辑 |
| **Service** | 业务逻辑处理、事务控制 | 接口与实现分离 |
| **Mapper** | 数据库操作 | 继承 `BaseMapper<T>` |
| **Config** | 配置类 | 使用 `@Configuration` |

---

## 四、公共模块设计（oJudge-backend-common）

### 4.1 目录结构

```
common/src/main/java/com/adcage/ojudgebackendmodel/
├── annotation/          # 自定义注解
│   └── AuthCheck.java
├── common/              # 通用类
│   ├── BaseResponse.java      # 统一响应体
│   ├── ErrorCode.java         # 错误码枚举
│   ├── ResultUtils.java       # 响应工具类
│   ├── PageRequest.java       # 分页请求
│   └── DeleteRequest.java     # 删除请求
├── constant/            # 常量类
│   ├── UserConstant.java
│   ├── FileConstant.java
│   └── CommonConstant.java
├── exception/           # 异常处理
│   ├── BusinessException.java
│   ├── ThrowUtils.java
│   └── GlobalExceptionHandler.java
├── config/              # 公共配置
│   └── JsonConfig.java
└── utils/               # 工具类
    ├── SqlUtils.java
    ├── NetUtils.java
    └── SpringContextUtils.java
```

### 4.2 统一响应体设计

```java
@Data
public class BaseResponse<T> implements Serializable {
    private int code;        // 状态码
    private T data;          // 数据
    private String message;  // 消息

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }
}
```

**使用规范**：
- 所有Controller方法返回 `BaseResponse<T>`
- 通过 `ResultUtils` 工具类构建响应

```java
// 成功响应
return ResultUtils.success(data);

// 失败响应
return ResultUtils.error(ErrorCode.PARAMS_ERROR);
```

### 4.3 错误码枚举

```java
public enum ErrorCode {
    SUCCESS(0, "ok"),
    PARAMS_ERROR(40000, "请求参数错误"),
    NOT_LOGIN_ERROR(40100, "未登录"),
    NO_AUTH_ERROR(40101, "无权限"),
    NOT_FOUND_ERROR(40400, "请求数据不存在"),
    FORBIDDEN_ERROR(40300, "禁止访问"),
    SYSTEM_ERROR(50000, "系统内部异常"),
    OPERATION_ERROR(50001, "操作失败");

    private final int code;
    private final String message;
}
```

**规范**：
- 4xxxx 客户端错误
- 5xxxx 服务端错误
- 每个错误码必须有明确的message

### 4.4 全局异常处理

```java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> businessExceptionHandler(BusinessException e) {
        log.error("BusinessException", e);
        return ResultUtils.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, "系统错误");
    }
}
```

**规范**：
- 业务异常抛出 `BusinessException`
- 使用 `ThrowUtils.throwIf()` 简化异常抛出

```java
ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
```

### 4.5 自定义注解

```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AuthCheck {
    String mustRole() default "";
}
```

**使用示例**：
```java
@PostMapping("/delete")
@AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
    // ...
}
```

---

## 五、数据模型模块（oJudge-backend-model）

### 5.1 目录结构

```
model/src/main/java/com/adcage/ojudgebackendmodel/
├── entity/              # 实体类（对应数据库表）
│   ├── User.java
│   ├── Question.java
│   └── QuestionSubmit.java
├── dto/                 # 数据传输对象
│   ├── user/
│   │   ├── UserAddRequest.java
│   │   ├── UserUpdateRequest.java
│   │   ├── UserQueryRequest.java
│   │   └── UserLoginRequest.java
│   └── question/
├── vo/                  # 视图对象（返回给前端）
│   ├── UserVO.java
│   └── LoginUserVO.java
├── enums/               # 枚举类
│   ├── UserRoleEnum.java
│   └── JudgeInfoMessageEnum.java
└── codesandbox/         # 特定业务模型
```

### 5.2 实体类规范

```java
@TableName(value = "user")
@Data
public class User implements Serializable {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String userAccount;
    private String userPassword;
    private String userName;
    private String userAvatar;
    private String userRole;

    private Date createTime;
    private Date updateTime;

    @TableLogic
    private Integer isDelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
```

**关键注解**：
- `@TableName`：指定表名
- `@TableId(type = IdType.ASSIGN_ID)`：主键自动生成
- `@TableLogic`：逻辑删除字段
- `@TableField(exist = false)`：非数据库字段

### 5.3 DTO 设计规范

**命名规范**：
- `XxxAddRequest`：新增请求
- `XxxUpdateRequest`：更新请求
- `XxxQueryRequest`：查询请求
- `XxxRequest`：通用请求

**示例**：
```java
@Data
public class UserAddRequest implements Serializable {
    private String userName;
    private String userAccount;
    private String userAvatar;
    private String userRole;

    private static final long serialVersionUID = 1L;
}
```

**规范**：
- 所有DTO实现 `Serializable`
- 只包含必要字段，不包含敏感信息
- 使用 `@Data` 注解

### 5.4 VO 设计规范

```java
@Data
public class UserVO implements Serializable {
    private Long id;
    private String userName;
    private String userAvatar;
    private String userProfile;
    private String userRole;
    private Date createTime;

    private static final long serialVersionUID = 1L;
}
```

**规范**：
- VO用于返回给前端，**不包含敏感字段**（如密码）
- 通过 `BeanUtils.copyProperties()` 从Entity转换

---

## 六、服务间调用（oJudge-backend-service-client）

### 6.1 Feign Client 定义

```java
@FeignClient(name = "oJudge-backend-user-service", path = "/api/user/inner")
public interface UserFeignClient {

    @GetMapping("/get/id")
    User getById(@RequestParam("userId") long userId);

    @GetMapping("/get/ids")
    List<User> listByIds(@RequestParam("idList") Collection<Long> idList);

    // 默认方法实现通用逻辑
    default User getLoginUser(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(USER_LOGIN_STATE);
        User currentUser = (User) userObj;
        if (currentUser == null || currentUser.getId() == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        return currentUser;
    }
}
```

**规范**：
- `name`：目标服务名称（与Nacos注册名一致）
- `path`：服务内部调用路径前缀
- 使用 `@RequestParam` 明确参数名
- 可在接口中定义 `default` 方法实现通用逻辑

### 6.2 Inner Controller 实现

```java
@RestController
@RequestMapping("/inner")
public class UserInnerController implements UserFeignClient {

    @Resource
    private UserService userService;

    @Override
    @GetMapping("/get/id")
    public User getById(@RequestParam("userId") long userId) {
        return userService.getById(userId);
    }
}
```

**规范**：
- 实现对应的 `FeignClient` 接口
- 路径为 `/inner`，与对外API分离
- **不进行权限校验**（内部调用信任）

---

## 七、Controller 层编写规范

### 7.1 基本结构

```java
@RestController
@RequestMapping("/")
@Slf4j
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest request) {
        // 1. 参数校验
        if (request == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        String userAccount = request.getUserAccount();
        String userPassword = request.getUserPassword();
        if (StringUtils.isAnyBlank(userAccount, userPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        // 2. 调用Service
        long result = userService.userRegister(userAccount, userPassword, checkPassword);

        // 3. 返回结果
        return ResultUtils.success(result);
    }
}
```

### 7.2 编写规范

**1. 注解使用**：
```java
@RestController          // RESTful API
@RequestMapping("/")     // 路径前缀
@Slf4j                   // 日志
```

**2. 依赖注入**：
```java
@Resource  // 推荐使用（按名称注入）
// 或
@Autowired // 按类型注入
```

**3. 参数校验**：
```java
// 空值校验
if (request == null) {
    throw new BusinessException(ErrorCode.PARAMS_ERROR);
}

// 字符串校验
if (StringUtils.isAnyBlank(userAccount, userPassword)) {
    throw new BusinessException(ErrorCode.PARAMS_ERROR);
}

// 数值校验
if (id <= 0) {
    throw new BusinessException(ErrorCode.PARAMS_ERROR);
}

// 业务校验
ThrowUtils.throwIf(size > 20, ErrorCode.PARAMS_ERROR);
```

**4. 分页查询**：
```java
@PostMapping("/list/page/vo")
public BaseResponse<Page<UserVO>> listUserVOByPage(@RequestBody UserQueryRequest request) {
    long current = request.getCurrent();
    long size = request.getPageSize();

    // 限制爬虫
    ThrowUtils.throwIf(size > 20, ErrorCode.PARAMS_ERROR);

    Page<User> userPage = userService.page(
        new Page<>(current, size),
        userService.getQueryWrapper(request)
    );

    // 转换为VO
    Page<UserVO> userVOPage = new Page<>(current, size, userPage.getTotal());
    List<UserVO> userVO = userService.getUserVO(userPage.getRecords());
    userVOPage.setRecords(userVO);

    return ResultUtils.success(userVOPage);
}
```

**5. 权限控制**：
```java
@PostMapping("/delete")
@AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
    // ...
}
```

### 7.3 注释规范

```java
/**
 * 用户注册
 *
 * @param userRegisterRequest 注册请求
 * @return 新用户ID
 */
@PostMapping("/register")
public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
    // ...
}
```

---

## 八、Service 层编写规范

### 8.1 接口定义

```java
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 获取查询条件
     *
     * @param userQueryRequest 查询请求
     * @return QueryWrapper
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);
}
```

**规范**：
- 继承 `IService<Entity>`（MyBatis-Plus）
- 方法命名清晰，参数明确
- 必须添加JavaDoc注释

### 8.2 实现类

```java
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
        // 1. 参数校验
        if (StringUtils.isAnyBlank(userAccount, userPassword, checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户账号过短");
        }

        // 2. 业务逻辑
        synchronized (userAccount.intern()) {
            // 账户不能重复
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("userAccount", userAccount);
            long count = this.baseMapper.selectCount(queryWrapper);
            if (count > 0) {
                throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号重复");
            }

            // 3. 加密密码
            String encryptPassword = DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());

            // 4. 插入数据
            User user = new User();
            user.setUserAccount(userAccount);
            user.setUserPassword(encryptPassword);
            boolean saveResult = this.save(user);
            if (!saveResult) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "注册失败");
            }
            return user.getId();
        }
    }
}
```

**规范**：
- 使用 `@Service` 注解
- 继承 `ServiceImpl<Mapper, Entity>`
- 业务逻辑完整，包含参数校验、异常处理
- 使用 `this.baseMapper` 或 MyBatis-Plus 提供的方法

---

## 九、Mapper 层编写规范

```java
public interface UserMapper extends BaseMapper<User> {
    // 继承 BaseMapper 即可获得基础CRUD方法
    // 如需自定义SQL，在此添加方法并在XML中实现
}
```

**规范**：
- 继承 `BaseMapper<Entity>`
- 无需添加 `@Mapper` 注解（启动类使用 `@MapperScan`）
- 简单查询使用 MyBatis-Plus 提供的方法
- 复杂查询编写XML或使用 `QueryWrapper`

---

## 十、配置文件规范

### 10.1 application.yml 结构

```yaml
spring:
  application:
    name: oJudge-backend-user-service  # 服务名称
  profiles:
    active: dev                         # 环境
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/oJudge
    username: root
    password: 123456
  redis:
    database: 2
    host: localhost
    port: 6379
    password: 123456
  session:
    store-type: redis                   # Session存储方式
    timeout: 2592000                    # 30天
  cloud:
    nacos:
      discovery:
        server-addr: 127.0.0.1:8848     # Nacos地址

server:
  port: 8171                            # 服务端口
  servlet:
    context-path: /api/user             # 上下文路径

mybatis-plus:
  configuration:
    map-underscore-to-camel-case: false
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
  global-config:
    db-config:
      logic-delete-field: isDelete      # 逻辑删除字段
      logic-delete-value: 1
      logic-not-delete-value: 0
```

### 10.2 网关配置

```yaml
spring:
  cloud:
    nacos:
      discovery:
        server-addr: 127.0.0.1:8848
    gateway:
      routes:
        - id: oJudge-backend-user-service
          uri: lb://oJudge-backend-user-service    # 负载均衡
          predicates:
            - Path=/api/user/**                    # 路径匹配
        - id: oJudge-backend-question-service
          uri: lb://oJudge-backend-question-service
          predicates:
            - Path=/api/question/**
```

---

## 十一、启动类规范

```java
@SpringBootApplication
@MapperScan("com.adcage.ojudgebackenduserservice.mapper")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.adcage.ojudgebackendserviceclient.service")
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}
```

**必要注解**：
- `@SpringBootApplication`：Spring Boot应用
- `@MapperScan`：扫描Mapper接口
- `@EnableDiscoveryClient`：启用服务注册
- `@EnableFeignClients`：启用Feign客户端

---

## 十二、代码风格规范

### 12.1 命名规范

| 类型 | 规范 | 示例 |
|------|------|------|
| 类名 | 大驼峰 | `UserController` |
| 方法名 | 小驼峰 | `getUserById` |
| 变量名 | 小驼峰 | `userAccount` |
| 常量 | 全大写下划线 | `USER_LOGIN_STATE` |
| 包名 | 全小写 | `com.adcage.ojudge` |

### 12.2 注释规范

```java
/**
 * 类注释：简要说明类的作用
 *
 * @author 作者
 */
public class UserService {

    /**
     * 方法注释：说明方法功能
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    public User getUserById(Long userId) {
        // 单行注释：解释关键逻辑
        return userMapper.selectById(userId);
    }
}
```

### 12.3 日志规范

```java
@Slf4j
public class UserServiceImpl {

    public void someMethod() {
        log.info("用户登录，账号：{}", userAccount);
        log.warn("密码错误次数过多，账号：{}", userAccount);
        log.error("系统异常", exception);
    }
}
```

---

## 十三、最佳实践

### 13.1 参数校验

```java
// 1. 使用 Apache Commons Lang3
if (StringUtils.isAnyBlank(userAccount, userPassword)) {
    throw new BusinessException(ErrorCode.PARAMS_ERROR);
}

// 2. 使用 ThrowUtils 简化
ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);

// 3. 业务校验
if (userAccount.length() < 4) {
    throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号过短");
}
```

### 13.2 对象转换

```java
// Entity -> VO
UserVO userVO = new UserVO();
BeanUtils.copyProperties(user, userVO);

// Request -> Entity
User user = new User();
BeanUtils.copyProperties(userAddRequest, user);
```

### 13.3 分页查询

```java
// 1. 构建分页对象
Page<User> page = new Page<>(current, size);

// 2. 构建查询条件
QueryWrapper<User> queryWrapper = new QueryWrapper<>();
queryWrapper.eq("userRole", "admin");

// 3. 执行查询
Page<User> userPage = userService.page(page, queryWrapper);
```

### 13.4 事务管理

```java
@Transactional(rollbackFor = Exception.class)
public void updateUser(User user) {
    // 业务逻辑
}
```

---

## 十四、常见问题

### 14.1 跨域问题

在网关配置跨域：

```java
@Configuration
public class CorsConfig {
    @Bean
    public CorsWebFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("*");
        config.addAllowedMethod("*");
        config.addAllowedHeader("*");
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsWebFilter(source);
    }
}
```

### 14.2 Session共享

```yaml
spring:
  session:
    store-type: redis
  redis:
    host: localhost
    port: 6379
```

### 14.3 服务调用超时

```yaml
feign:
  client:
    config:
      default:
        connectTimeout: 5000
        readTimeout: 5000
```

---

## 十五、总结

### 核心原则

1. **模块化**：职责清晰，模块独立
2. **规范化**：统一命名、注释、异常处理
3. **复用性**：公共代码抽取到 common 和 model
4. **可维护性**：代码简洁，逻辑清晰
5. **安全性**：参数校验、权限控制、敏感信息脱敏

### 开发流程

1. 在 `model` 模块定义 Entity、DTO、VO
2. 在 `common` 模块添加通用工具类
3. 在业务服务中实现 Mapper、Service、Controller
4. 在 `service-client` 定义 Feign 接口
5. 在对应服务实现 Inner Controller
6. 在网关配置路由规则

### 注意事项

- 所有对外接口返回 `BaseResponse<T>`
- 使用 `ResultUtils` 构建响应
- 异常统一抛出 `BusinessException`
- 敏感信息不返回给前端（使用VO）
- 服务间调用使用 Feign Client
- 配置文件敏感信息使用环境变量

---

**本指南适用于 Spring Cloud Alibaba 微服务架构开发。**
