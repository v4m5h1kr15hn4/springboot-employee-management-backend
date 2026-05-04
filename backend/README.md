# 🔧 Backend — Spring Boot REST API

This document explains the key technical decisions made in the backend of the **Employee Management System Portal**.

---

## 📦 Dependencies

| Dependency | Purpose |
|---|---|
| `spring-boot-starter-webmvc` | Builds the REST API layer — handles HTTP requests, routing, and responses |
| `spring-boot-starter-data-jpa` | Integrates JPA/Hibernate for database access and ORM mapping |
| `postgresql` | JDBC driver for connecting to a PostgreSQL production database |
| `h2` | Embedded in-memory database used for local development and testing without needing a real DB |
| `spring-boot-h2console` | Enables the H2 web console UI at `/h2-console` for inspecting the in-memory database |
| `spring-boot-devtools` | Hot-reload support during development — auto-restarts the server on code changes |
| `lombok` | Eliminates boilerplate code by auto-generating getters, setters, constructors, `toString`, etc. via annotations |
| `spring-boot-starter-data-jpa-test` | JPA-specific testing utilities |
| `spring-boot-starter-webmvc-test` | MockMvc support for testing REST controllers |

---

## 🏗️ Why Constructor Injection Over Field Injection?

In this project, **constructor injection** is used across all controllers and services instead of field injection (`@Autowired` on fields).

### ❌ Field Injection (what we avoided)
```java
@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService; // field injection
}
```

### ✅ Constructor Injection (what we used)
```java
@RestController
public class EmployeeController {

    private final EmployeeService employeeService; // final — immutable

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService; // constructor injection
    }
}
```

### Why constructor injection is better

| Reason | Explanation |
|---|---|
| **`final` fields** | Dependencies can be declared `final`, making the class truly immutable after construction |
| **Testability** | You can pass mock dependencies directly via the constructor in unit tests — no Spring context needed |
| **Fail-fast** | If a required dependency is missing, the app fails at startup with a clear error — not silently at runtime |
| **No hidden dependencies** | All required dependencies are visible in the constructor signature — nothing is injected behind the scenes |
| **Spring best practice** | The Spring team officially recommends constructor injection for mandatory dependencies |

> Starting from **Spring 4.3+**, if a class has only one constructor, `@Autowired` is not even required — Spring auto-detects and injects it automatically.

---

## 🌐 Why Global CORS Config Instead of `@CrossOrigin` on Each Controller?

### ❌ What we avoided — per-controller CORS
```java
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/employee")
public class EmployeeController { ... }

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/department")
public class DepartmentController { ... }

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/location")
public class LocationController { ... }
```

### ✅ What we used — one centralized global config
```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("http://*:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
```

### Why global CORS config is better

| Reason | Explanation |
|---|---|
| **Single source of truth** | CORS rules are defined in one place — any change applies everywhere instantly |
| **No repetition (DRY)** | No need to add `@CrossOrigin` to every controller or every new controller added in future |
| **Consistent behaviour** | All endpoints follow the exact same CORS policy — no risk of forgetting to annotate a new controller |
| **Wildcard pattern support** | `allowedOriginPatterns("http://*:3000")` covers any host on port 3000 (useful for Docker/local setups) |
| **Supports credentials** | `allowCredentials(true)` works reliably in the global config — it can cause issues when mixed with `@CrossOrigin` |
| **Maintainability** | When deploying to production and switching origins, you update **one file**, not three or more controllers |

---

## 📄 License

[MIT](https://opensource.org/license/mit/)
