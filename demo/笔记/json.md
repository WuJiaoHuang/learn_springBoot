# 为什么使用result.success()返回的就是json格式



## 一、关键点总结

**result返回的是对象 ≠ 自动转 JSON**

对象的自动 JSON 转换需要**三个条件同时满足**：

---

## 二、JSON 转换的必需条件

### 条件1：必须是 **@RestController** 或方法有 **@ResponseBody**
```java
// 情况1：@RestController（类级别）
@RestController  // ← 关键！
public class MyController {
    @GetMapping("/test1")
    public User test1() {
        return new User("张三", 20);  // 会自动转JSON
    }
}

// 情况2：@Controller + @ResponseBody（方法级别）
@Controller  // 不是 @RestController！
public class MyController {
    @GetMapping("/test2")
    @ResponseBody  // ← 必须有这个！
    public User test2() {
        return new User("李四", 25);  // 会转JSON
    }
}

// 情况3：@Controller 没有 @ResponseBody
@Controller
public class MyController {
    @GetMapping("/test3")
    public User test3() {  // 没有 @ResponseBody！
        return new User("王五", 30);  // ❌ 不会转JSON！会找名为"User"的视图
    }
}
```

### 条件2：必须有 **Jackson 依赖**（Spring Boot Web 已包含）
```xml
<!-- Spring Boot Web 已经包含了 Jackson -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <!-- 包含了：
         jackson-databind
         jackson-core
         jackson-annotations -->
</dependency>

<!-- 如果手动添加，需要这三个 -->
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
</dependency>
```

### 条件3：方法返回的是 **对象**（不是视图名）
```java
// 返回对象 → 转JSON
@GetMapping("/return-object")
public User returnObject() {
    return new User("张三", 20);  // 转JSON
}

// 返回String → 可能不是JSON！
@GetMapping("/return-string")
public String returnString() {
    return "hello";  // ❌ 直接返回字符串"hello"，不是JSON！
    // 返回：hello（纯文本）
}

@GetMapping("/return-json-string")
public String returnJsonString() {
    return "{\"name\":\"张三\"}";  // ❌ 返回JSON字符串，但不是对象转换的
    // 返回：{"name":"张三"}（字符串形式）
}
```

---

## 三、各种返回类型的测试

### 测试代码：
```java
@RestController
public class TestController {
    
    // 1. 返回自定义对象 → JSON
    @GetMapping("/test1")
    public User test1() {
        return new User("张三", 20);
    }
    // 响应：{"name":"张三","age":20}
    
    // 2. 返回基本类型包装对象 → JSON
    @GetMapping("/test2")
    public Integer test2() {
        return 100;  // Integer对象
    }
    // 响应：100（虽然是基本类型包装，但也是对象）
    
    // 3. 返回基本类型 → JSON
    @GetMapping("/test3")
    public int test3() {
        return 200;  // int基本类型
    }
    // 响应：200
    
    // 4. 返回String → 纯文本
    @GetMapping("/test4")
    public String test4() {
        return "hello";  // String对象
    }
    // 响应：hello（纯文本，不是{"hello"}！）
    
    // 5. 返回Map → JSON
    @GetMapping("/test5")
    public Map<String, Object> test5() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "李四");
        return map;
    }
    // 响应：{"name":"李四"}
    
    // 6. 返回List → JSON数组
    @GetMapping("/test6")
    public List<User> test6() {
        return Arrays.asList(new User("王五", 30));
    }
    // 响应：[{"name":"王五","age":30}]
}
```

---

## 四、特殊情况分析

### 情况1：没有 Jackson 依赖
```xml
<!-- 如果移除了 Jackson -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <!-- 排除 Jackson -->
    <exclusions>
        <exclusion>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

**结果**：返回对象时会报错：
```
500 Internal Server Error
Content-Type: text/html  ← 不是 application/json！
```

### 情况2：返回 void
```java
@GetMapping("/void")
public void testVoid() {
    // 什么都不返回
}
// 响应：空响应体，状态码200
```

### 情况3：返回 ResponseEntity
```java
@GetMapping("/response-entity")
public ResponseEntity<User> testResponseEntity() {
    User user = new User("张三", 20);
    return ResponseEntity.ok()
            .header("X-Custom", "value")
            .body(user);  // 也会转JSON
}
```

---

## 五、Content-Type 的确定

Spring 会根据返回类型自动设置 `Content-Type`：

```java
// 查看响应的 Content-Type
@GetMapping("/check-content-type")
public ResponseEntity<String> check() {
    return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_JSON)  // 明确指定
            .body("{\"status\":\"ok\"}");
}
```

**自动设置的规则**：
- 返回对象：`Content-Type: application/json`
- 返回String：`Content-Type: text/plain;charset=UTF-8`
- 返回byte[]：`Content-Type: application/octet-stream`
