# API REST - Gestión de Productos

API REST desarrollada con Spring Boot siguiendo una **Arquitectura Hexagonal (Ports & Adapters)** y principios **SOLID**. Incluye autenticación JWT y documentación con Swagger.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Arquitectura](#arquitectura)
- [Tecnologías](#tecnologías)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Requisitos](#requisitos)
- [Configuración](#configuración)
- [Ejecución](#ejecución)
- [Endpoints](#endpoints)
- [Autenticación JWT](#autenticación-jwt)
- [Documentación API](#documentación-api)
- [Tests](#tests)
- [Autor](#autor)

## ✨ Características

- ✅ Arquitectura Hexagonal (Ports & Adapters)
- ✅ Principios SOLID
- ✅ Autenticación JWT
- ✅ Seguridad con Spring Security
- ✅ Documentación API con Swagger/OpenAPI
- ✅ Validación de datos
- ✅ Manejo centralizado de excepciones
- ✅ Mapeo de objetos con MapStruct
- ✅ Tests unitarios e integración
- ✅ Base de datos PostgreSQL (producción) / H2 (tests)

## 🏗️ Arquitectura

El proyecto sigue una **Arquitectura Hexagonal** que separa la lógica de negocio de la infraestructura:

```
┌─────────────────────────────────────────────────────────┐
│                    ADAPTERS (Entrada)                    │
│  ┌──────────────────┐  ┌─────────────────────────────┐  │
│  │   Controllers    │  │   ServiceAdapters          │  │
│  │  - ProductCtrl   │  │  - ProductServiceAdapter   │  │
│  │  - AuthController│  │  - UserServiceAdapter      │  │
│  └────────┬─────────┘  └──────────────┬──────────────┘  │
└───────────┼────────────────────────────┼─────────────────┘
            │                            │
            ▼                            ▼
┌─────────────────────────────────────────────────────────┐
│                      PORTS                              │
│  ┌──────────────────┐  ┌─────────────────────────────┐  │
│  │  Input Ports     │  │  Output Ports               │  │
│  │  - ProductPort   │  │  - ProductRepository       │  │
│  │  - UserPort      │  │  - UserRepository          │  │
│  │                  │  │  - JwtTokenGenerator      │  │
│  │                  │  │  - PasswordEncoder        │  │
│  │                  │  │  - AuthenticationService  │  │
│  └──────────────────┘  └─────────────────────────────┘  │
└───────────┬────────────────────────────┬─────────────────┘
            │                            │
            ▼                            ▼
┌─────────────────────────────────────────────────────────┐
│                    DOMAIN                               │
│  ┌──────────────────┐  ┌─────────────────────────────┐  │
│  │  Models          │  │  Services                   │  │
│  │  - Product       │  │  - ProductService           │  │
│  │  - User          │  │  - UserService              │  │
│  │                  │  │                            │  │
│  │  Exceptions      │  │                            │  │
│  │  - NotFoundEx    │  │                            │  │
│  │  - BadRequestEx   │  │                            │  │
│  └──────────────────┘  └─────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
            │                            │
            ▼                            ▼
┌─────────────────────────────────────────────────────────┐
│              ADAPTERS (Salida) / INFRASTRUCTURE         │
│  ┌──────────────────┐  ┌─────────────────────────────┐  │
│  │  Persistence     │  │  Security                   │  │
│  │  - JPA Entities  │  │  - JwtAuthenticationFilter │  │
│  │  - Repositories  │  │  - SecurityConfig          │  │
│  │  - Mappers       │  │  - JwtTokenValidator       │  │
│  │                  │  │                            │  │
│  │  Services        │  │  Config                     │  │
│  │  - JwtTokenGen   │  │  - ServiceConfig           │  │
│  │  - PasswordEnc    │  │  - SwaggerConfig           │  │
│  └──────────────────┘  └─────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
```

### Capas

1. **Domain**: Lógica de negocio pura, sin dependencias de infraestructura
2. **Ports**: Interfaces que definen contratos (input/output)
3. **Adapters**: Implementaciones que conectan el dominio con el exterior
4. **Infrastructure**: Implementaciones técnicas (JPA, Security, etc.)

## 🛠️ Tecnologías

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Security** - Autenticación y autorización
- **JWT (JSON Web Tokens)** - Autenticación stateless
- **Spring Data JPA** - Persistencia
- **PostgreSQL** - Base de datos (producción)
- **H2** - Base de datos (tests)
- **MapStruct** - Mapeo de objetos
- **Lombok** - Reducción de boilerplate
- **Swagger/OpenAPI** - Documentación API
- **JUnit 5** - Testing
- **Mockito** - Mocks en tests
- **Gradle** - Gestión de dependencias

## 📁 Estructura del Proyecto

```
src/main/java/co/mil/fac/cetad/app/
├── adapter/                    # Adaptadores de entrada
│   ├── ProductServiceAdapter   # Adapta ProductPort a ProductService
│   └── UserServiceAdapter      # Adapta UserPort a UserService
│
├── controller/                 # Controladores REST
│   ├── ProductController       # Endpoints de productos
│   └── AuthController          # Endpoints de autenticación
│
├── domain/                     # Capa de dominio (lógica de negocio)
│   ├── model/                  # Modelos de dominio
│   │   ├── Product             # Modelo de dominio Product
│   │   └── User                # Modelo de dominio User
│   └── exception/              # Excepciones de dominio
│       ├── NotFoundException
│       ├── BadRequestException
│       └── ...
│
├── infrastructure/             # Infraestructura técnica
│   ├── config/                 # Configuraciones
│   │   ├── SecurityConfig      # Configuración de seguridad
│   │   ├── ServiceConfig       # Configuración de servicios
│   │   └── SwaggerConfig       # Configuración de Swagger
│   ├── persistence/            # Persistencia
│   │   ├── entity/             # Entidades JPA
│   │   ├── jpa/                # Repositorios JPA
│   │   ├── mapper/             # Mappers Entity <-> Domain
│   │   └── *RepositoryImpl     # Implementaciones de repositorios
│   ├── security/               # Seguridad
│   │   ├── JwtAuthenticationFilter
│   │   ├── JwtTokenValidator
│   │   └── ...
│   ├── service/                # Servicios de infraestructura
│   │   ├── JwtTokenGeneratorImpl
│   │   ├── PasswordEncoderImpl
│   │   └── AuthenticationServiceImpl
│   ├── dto/                    # DTOs
│   ├── mapper/                 # Mappers DTO <-> Domain
│   ├── exception/              # Manejo de excepciones
│   └── constant/              # Constantes
│
├── port/                       # Puertos (interfaces)
│   ├── ProductPort             # Puerto de entrada para productos
│   ├── UserPort                # Puerto de entrada para usuarios
│   ├── ProductRepository       # Puerto de salida (persistencia)
│   ├── UserRepository          # Puerto de salida (persistencia)
│   ├── JwtTokenGenerator       # Puerto de salida (JWT)
│   ├── PasswordEncoder         # Puerto de salida (encriptación)
│   └── AuthenticationService   # Puerto de salida (autenticación)
│
└── service/                    # Servicios de dominio
    ├── ProductService          # Lógica de negocio de productos
    └── UserService             # Lógica de negocio de usuarios
```

## 📋 Requisitos

- **Java 17** o superior
- **Gradle 7.x** o superior
- **PostgreSQL 14+** (para producción)
- **Docker** (opcional, para PostgreSQL)

## ⚙️ Configuración

### Base de Datos

Configura la conexión a PostgreSQL en `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:54322/fac
    username: cetad
    password: admin
  jpa:
    generate-ddl: true
    hibernate:
      ddl-auto: update
```

### JWT

Configura el secreto y expiración del token JWT:

```yaml
jwt:
  secret: 11d8433ad8b7780bafa9e67d680355038d0f10378d9802564d458da145872f98
  expiration: 86400000  # 24 horas en milisegundos
```

## 🚀 Ejecución

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd app
```

### 2. Configurar base de datos

Asegúrate de tener PostgreSQL corriendo y configurado según `application.yml`.

### 3. Compilar y ejecutar

```bash
# Compilar
./gradlew build

# Ejecutar
./gradlew bootRun
```

O usando Gradle Wrapper:

```bash
# Windows
gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

### 4. Acceder a la aplicación

- **API Base URL**: `http://localhost:8080`
- **Swagger UI**: `http://localhost:8080/swagger-ui/index.html#`
- **API Docs**: `http://localhost:8080/v3/api-docs`
- **Actuator Health**: `http://localhost:8080/actuator/health`
- **Actuator Metrics**: `http://localhost:8080/actuator/metrics`

## 📡 Endpoints

### Autenticación

#### Registrar Usuario
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "usuario",
  "password": "password123"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "usuario"
}
```

#### Iniciar Sesión
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "usuario",
  "password": "password123"
}
```

**Respuesta:** Igual que register

### Productos

#### Obtener Todos los Productos (Público)
```http
GET /products
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "name": "Producto 1",
    "description": "Descripción del producto"
  }
]
```

#### Obtener Producto por ID (Requiere JWT)
```http
GET /products/{id}
Authorization: Bearer {token}
```

#### Buscar Productos por Nombre (Requiere JWT)
```http
GET /products/search?name={nombre}
Authorization: Bearer {token}
```

#### Crear Producto (Requiere JWT)
```http
POST /products
Authorization: Bearer {token}
Content-Type: application/json

{
  "name": "Nuevo Producto",
  "description": "Descripción del nuevo producto"
}
```

#### Actualizar Producto (Requiere JWT)
```http
PUT /products/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "name": "Producto Actualizado",
  "description": "Nueva descripción"
}
```

#### Eliminar Producto (Requiere JWT)
```http
DELETE /products/{id}
Authorization: Bearer {token}
```

## 🔐 Autenticación JWT

### Flujo de Autenticación

1. **Registro/Login**: El usuario se registra o inicia sesión y recibe un token JWT
2. **Uso del Token**: El cliente incluye el token en el header `Authorization: Bearer {token}`
3. **Validación**: El `JwtAuthenticationFilter` valida el token en cada petición
4. **Autorización**: Spring Security verifica los permisos con `@Secured("ROLE_USER")`

### Endpoints Protegidos

Todos los endpoints de productos están protegidos **excepto**:
- `GET /products` - Obtener todos los productos (público)

### Ejemplo de Uso

```bash
# 1. Registrar usuario
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'

# 2. Obtener token (del response anterior)
TOKEN="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."

# 3. Usar token para acceder a endpoints protegidos
curl -X GET http://localhost:8080/products/1 \
  -H "Authorization: Bearer $TOKEN"
```

## 📚 Documentación API

La documentación interactiva está disponible en:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`

Incluye:
- Descripción de todos los endpoints
- Parámetros requeridos
- Ejemplos de request/response
- Indicador visual de endpoints protegidos (🔒)
- Prueba directa de endpoints desde el navegador

## 📊 Métricas y Monitoreo (Micrometer)

El proyecto utiliza **Micrometer** junto con **Spring Boot Actuator** para proporcionar métricas y monitoreo de la aplicación.

### ¿Qué es Micrometer?

Micrometer es una biblioteca de métricas que proporciona una abstracción para recopilar métricas de aplicaciones. Se integra perfectamente con Spring Boot Actuator para exponer métricas de la aplicación.

### Endpoints de Actuator

Los endpoints de Actuator están disponibles en `/actuator` y son **públicos** (no requieren autenticación):

#### Health Check
```http
GET /actuator/health
```

**Respuesta:**
```json
{
  "status": "UP"
}
```

#### Métricas
```http
GET /actuator/metrics
```

Lista todas las métricas disponibles.

#### Métrica Específica
```http
GET /actuator/metrics/{metricName}
```

Ejemplo:
```http
GET /actuator/metrics/http.server.requests
```

**Respuesta:**
```json
{
  "name": "http.server.requests",
  "description": "Number of HTTP server requests",
  "baseUnit": null,
  "measurements": [
    {
      "statistic": "COUNT",
      "value": 42
    },
    {
      "statistic": "TOTAL_TIME",
      "value": 1.234
    },
    {
      "statistic": "MAX",
      "value": 0.123
    }
  ],
  "availableTags": [
    {
      "tag": "method",
      "values": ["GET", "POST", "PUT", "DELETE"]
    },
    {
      "tag": "uri",
      "values": ["/products", "/api/auth/login"]
    },
    {
      "tag": "status",
      "values": ["200", "201", "404", "401"]
    }
  ]
}
```

### Métricas Automáticas Disponibles

Spring Boot Actuator proporciona automáticamente las siguientes métricas:

#### Métricas HTTP
- `http.server.requests` - Número de peticiones HTTP
  - Tags: `method`, `uri`, `status`, `exception`
  - Estadísticas: `count`, `totalTime`, `max`

#### Métricas JVM
- `jvm.memory.used` - Memoria usada
- `jvm.memory.max` - Memoria máxima
- `jvm.memory.committed` - Memoria comprometida
- `jvm.gc.pause` - Pausas de recolección de basura
- `jvm.threads.live` - Hilos activos
- `jvm.threads.daemon` - Hilos daemon
- `jvm.threads.peak` - Pico de hilos

#### Métricas de Base de Datos
- `jdbc.connections.active` - Conexiones activas
- `jdbc.connections.idle` - Conexiones inactivas
- `hikari.connections` - Conexiones del pool HikariCP

#### Métricas del Sistema
- `process.cpu.usage` - Uso de CPU del proceso
- `system.cpu.usage` - Uso de CPU del sistema
- `process.uptime` - Tiempo de actividad del proceso

### Ejemplos de Consulta de Métricas

#### Obtener todas las métricas disponibles
```bash
curl http://localhost:8080/actuator/metrics
```

#### Obtener métricas de peticiones HTTP
```bash
curl http://localhost:8080/actuator/metrics/http.server.requests
```

#### Obtener métricas de memoria JVM
```bash
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

#### Obtener métricas filtradas por tag
```bash
# Peticiones GET
curl "http://localhost:8080/actuator/metrics/http.server.requests?tag=method:GET"

# Peticiones a un endpoint específico
curl "http://localhost:8080/actuator/metrics/http.server.requests?tag=uri:/products"

# Peticiones con status 200
curl "http://localhost:8080/actuator/metrics/http.server.requests?tag=status:200"
```

#### Obtener múltiples tags
```bash
curl "http://localhost:8080/actuator/metrics/http.server.requests?tag=method:GET&tag=status:200"
```

### Configuración de Métricas

Las métricas están habilitadas por defecto. Para configurar endpoints adicionales, agrega en `application.yml`:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,metrics,info
  metrics:
    export:
      # Configuración para exportar a sistemas externos (Prometheus, etc.)
      prometheus:
        enabled: true
```

### Integración con Sistemas de Monitoreo

Micrometer puede integrarse con varios sistemas de monitoreo:

- **Prometheus**: Agregar dependencia `micrometer-registry-prometheus`
- **InfluxDB**: Agregar dependencia `micrometer-registry-influx`
- **CloudWatch**: Agregar dependencia `micrometer-registry-cloudwatch`
- **Datadog**: Agregar dependencia `micrometer-registry-datadog`

Ejemplo para Prometheus:

```gradle
implementation 'io.micrometer:micrometer-registry-prometheus'
```

Luego acceder a:
```http
GET /actuator/prometheus
```

### Métricas Personalizadas

Para agregar métricas personalizadas, puedes inyectar `MeterRegistry`:

```java
@Service
public class ProductService {
    
    private final MeterRegistry meterRegistry;
    private final Counter productCreatedCounter;
    
    public ProductService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
        this.productCreatedCounter = Counter.builder("products.created")
            .description("Number of products created")
            .register(meterRegistry);
    }
    
    public Product createProduct(Product product) {
        // Lógica de creación
        productCreatedCounter.increment();
        return savedProduct;
    }
}
```

### Endpoints de Actuator Disponibles

| Endpoint | Descripción | URL |
|----------|-------------|-----|
| `/actuator/health` | Estado de salud de la aplicación | `http://localhost:8080/actuator/health` |
| `/actuator/metrics` | Lista todas las métricas | `http://localhost:8080/actuator/metrics` |
| `/actuator/metrics/{name}` | Detalles de una métrica específica | `http://localhost:8080/actuator/metrics/http.server.requests` |
| `/actuator/info` | Información de la aplicación | `http://localhost:8080/actuator/info` |

### Notas Importantes

- Los endpoints de Actuator son **públicos** (no requieren autenticación JWT)
- Las métricas se recopilan automáticamente sin configuración adicional
- Las métricas están disponibles en tiempo real
- Para producción, considera proteger los endpoints de Actuator o exponer solo los necesarios

## 🧪 Tests

### Ejecutar Tests

```bash
# Todos los tests
./gradlew test

# Solo tests unitarios
./gradlew test --tests "*Test"

# Solo tests de integración
./gradlew test --tests "*IntegrationTest"
```

### Cobertura de Tests

- **Tests Unitarios**: `ProductServiceTest` - Prueba la lógica de negocio
- **Tests de Integración**: `ProductControllerIntegrationTest` - Prueba los endpoints REST

### Configuración de Tests

Los tests usan H2 (base de datos en memoria) configurada en `src/test/resources/application-test.yml`.

## 🏛️ Principios SOLID Aplicados

- **S - Single Responsibility**: Cada clase tiene una única responsabilidad
- **O - Open/Closed**: Abierto a extensión, cerrado a modificación (puertos/interfaces)
- **L - Liskov Substitution**: Las implementaciones pueden sustituirse sin romper el código
- **I - Interface Segregation**: Interfaces específicas (ProductPort, UserPort, etc.)
- **D - Dependency Inversion**: Dependencias de abstracciones (puertos), no de implementaciones

## 📝 Notas Adicionales

- Los servicios de dominio (`ProductService`, `UserService`) **no tienen anotaciones de Spring** para mantener la arquitectura hexagonal pura
- La configuración de servicios se realiza en `ServiceConfig` usando `@Bean`
- Los mensajes de error están centralizados en `Messages.java`
- El manejo de excepciones es centralizado en `RestExceptionHandler`

## 👤 Autor

**Julio Martinez**

---

## 📄 Licencia

Este proyecto es de uso interno.
