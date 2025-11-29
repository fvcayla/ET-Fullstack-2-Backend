# Inicio Rápido - TechStore Backend Spring Boot

## Requisitos Previos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+ instalado y corriendo

## Pasos Rápidos

### 1. Crear Base de Datos

```sql
CREATE DATABASE techstore_db;
```

### 2. Configurar Credenciales

Edita `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=tu_contraseña_mysql
```

### 3. Compilar y Ejecutar

```bash
# Desde la carpeta backend-spring
mvn clean install
mvn spring-boot:run
```

### 4. Verificar

- **API**: http://localhost:8080/api/v1/productos
- **Swagger**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/api/v1/auth/login (POST)

## Probar Autenticación

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@techstore.com","password":"admin123"}'
```

## Credenciales Iniciales

- **Admin**: admin@techstore.com / admin123
- **Vendedor**: vendedor@techstore.com / vendedor123
- **Cliente**: juan@example.com / user123

## Estructura de Carpetas

```
backend-spring/
├── src/main/java/com/techstore/
│   ├── config/          # Swagger, DataInitializer
│   ├── controller/v1/   # Controladores REST
│   ├── dto/             # DTOs
│   ├── model/           # Entidades JPA
│   ├── repository/      # Repositorios
│   ├── security/        # JWT y Security
│   └── service/         # Lógica de negocio
└── src/main/resources/
    └── application.properties
```

## Solución de Problemas

### Error: "Cannot connect to database"
- Verifica que MySQL esté corriendo
- Revisa las credenciales en `application.properties`

### Error: "Port 8080 already in use"
- Cambia el puerto en `application.properties`: `server.port=8081`

### Error de compilación
- Asegúrate de tener Java 17: `java -version`
- Limpia y recompila: `mvn clean install`

¡Listo! Tu backend Spring Boot está funcionando. 🚀


