# API Tienda - Spring Boot REST API

API REST completa para gestión de tienda desarrollada con Spring Boot 3.2.0, Java 17 y Maven.

## 🚀 Características

- **Arquitectura en capas**: Controller, Service, Repository, Entity, DTO, Exception, Config, Security
- **CRUD completo** para Producto y Cliente
- **Validaciones** con Jakarta Validation
- **Manejo global de errores** con respuestas personalizadas
- **Documentación Swagger/OpenAPI** interactiva
- **Base de datos H2** (desarrollo) y **MySQL** (producción)
- **Logging** configurado con niveles personalizados
- **DTOs** para transferencia de datos
- **JPA/Hibernate** para persistencia

## 📋 Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- MySQL 8+ (opcional, para perfil de producción)

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.2.0**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **Lombok** - Reducción de código boilerplate
- **H2 Database** - Base de datos en memoria para desarrollo
- **MySQL** - Base de datos para producción
- **SpringDoc OpenAPI** - Documentación Swagger

## 📦 Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/PadreGarcia/Api_Tienda.git
cd Api_Tienda
```

### 2. Compilar el proyecto
```bash
mvn clean install
```

### 3. Ejecutar la aplicación
```bash
# Con perfil H2 (por defecto)
mvn spring-boot:run

# O ejecutar el JAR
java -jar target/api_tienda-1.0.0.jar

# Con perfil MySQL
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

La aplicación estará disponible en: `http://localhost:8080`

## 📚 Endpoints de la API

### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/productos` | Crear un nuevo producto |
| GET | `/api/productos` | Obtener todos los productos |
| GET | `/api/productos/{id}` | Obtener producto por ID |
| PUT | `/api/productos/{id}` | Actualizar un producto |
| DELETE | `/api/productos/{id}` | Eliminar un producto |
| GET | `/api/productos/buscar?nombre={nombre}` | Buscar productos por nombre |
| GET | `/api/productos/categoria/{categoria}` | Obtener productos por categoría |

### Clientes

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/clientes` | Crear un nuevo cliente |
| GET | `/api/clientes` | Obtener todos los clientes |
| GET | `/api/clientes/{id}` | Obtener cliente por ID |
| PUT | `/api/clientes/{id}` | Actualizar un cliente |
| DELETE | `/api/clientes/{id}` | Eliminar un cliente |
| GET | `/api/clientes/email/{email}` | Obtener cliente por email |
| GET | `/api/clientes/buscar?nombre={nombre}` | Buscar clientes por nombre |

## 📝 Ejemplos de Uso

### Crear un Producto
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop Dell",
    "descripcion": "Laptop de 15 pulgadas",
    "precio": 1299.99,
    "stock": 10,
    "categoria": "Electrónica"
  }'
```

### Crear un Cliente
```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "email": "juan.perez@example.com",
    "telefono": "5551234567",
    "direccion": "Calle Principal 123",
    "ciudad": "Madrid",
    "codigoPostal": "28001"
  }'
```

### Obtener todos los Productos
```bash
curl http://localhost:8080/api/productos
```

## 📖 Documentación Swagger

Accede a la documentación interactiva de Swagger:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api-docs`

## 🗄️ Configuración de Base de Datos

### Perfil H2 (Desarrollo)
```yaml
spring:
  profiles:
    active: h2
  datasource:
    url: jdbc:h2:mem:tiendadb
    driver-class-name: org.h2.Driver
    username: sa
    password:
  h2:
    console:
      enabled: true
      path: /h2-console
```

**Consola H2**: `http://localhost:8080/h2-console`

### Perfil MySQL (Producción)
```yaml
spring:
  profiles:
    active: mysql
  datasource:
    url: jdbc:mysql://localhost:3306/tiendadb
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: root
```

## 🏗️ Estructura del Proyecto

```
src/main/java/com/padre/api_tienda/
├── ApiTiendaApplication.java
├── config/
│   └── OpenApiConfig.java
├── controller/
│   ├── ClienteController.java
│   └── ProductoController.java
├── dto/
│   ├── ClienteDTO.java
│   └── ProductoDTO.java
├── entity/
│   ├── Cliente.java
│   └── Producto.java
├── exception/
│   ├── DuplicateResourceException.java
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository/
│   ├── ClienteRepository.java
│   └── ProductoRepository.java
├── security/
│   └── SecurityPlaceholder.java
└── service/
    ├── ClienteService.java
    ├── ClienteServiceImpl.java
    ├── ProductoService.java
    └── ProductoServiceImpl.java
```

## ✅ Validaciones

### Producto
- `nombre`: Obligatorio, máximo 100 caracteres
- `descripcion`: Opcional, máximo 500 caracteres
- `precio`: Obligatorio, mayor que 0
- `stock`: Obligatorio, no negativo
- `categoria`: Opcional, máximo 50 caracteres

### Cliente
- `nombre`: Obligatorio, máximo 100 caracteres
- `apellido`: Obligatorio, máximo 100 caracteres
- `email`: Obligatorio, formato email válido, único
- `telefono`: Opcional, solo números, máximo 20 dígitos
- `direccion`: Opcional, máximo 200 caracteres
- `ciudad`: Opcional, máximo 50 caracteres
- `codigoPostal`: Opcional, solo números, máximo 10 dígitos

## 🛡️ Manejo de Errores

La API maneja errores de forma global con respuestas estructuradas:

```json
{
  "timestamp": "2025-11-20T23:28:46.887666232",
  "status": 400,
  "error": "Bad Request",
  "message": "Error de validación",
  "path": "/api/productos",
  "validationErrors": {
    "precio": "El precio debe ser mayor que 0",
    "stock": "El stock no puede ser negativo",
    "nombre": "El nombre es obligatorio"
  }
}
```

## 📊 Logging

El proyecto incluye configuración de logging básica:

- **Nivel raíz**: INFO
- **Nivel del proyecto**: DEBUG
- **Formato consola**: `%d{yyyy-MM-dd HH:mm:ss} - %msg%n`
- **Formato archivo**: `%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n`

## 🔒 Seguridad

El proyecto incluye un placeholder para configuración de seguridad futura. Para implementar seguridad:

1. Agregar dependencia: `spring-boot-starter-security`
2. Configurar autenticación y autorización
3. Implementar JWT o sesiones según necesidades

## 🧪 Testing

```bash
# Ejecutar tests
mvn test

# Ejecutar tests con cobertura
mvn test jacoco:report
```

## 📦 Empaquetar

```bash
# Crear JAR ejecutable
mvn clean package

# Ejecutar JAR
java -jar target/api_tienda-1.0.0.jar
```

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia Apache 2.0.

## 👥 Autor

**API Tienda**
- Email: contacto@apitienda.com

## 🎯 Próximas Mejoras

- [ ] Implementar Spring Security con JWT
- [ ] Agregar tests unitarios y de integración
- [ ] Implementar paginación en listados
- [ ] Agregar filtros avanzados de búsqueda
- [ ] Implementar cache con Redis
- [ ] Agregar métricas con Actuator
- [ ] Dockerizar la aplicación
