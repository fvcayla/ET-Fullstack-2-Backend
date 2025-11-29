# TechStore Backend - Spring Boot

Backend REST API desarrollado con Spring Boot para la aplicación TechStore.

## Requisitos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+ (o compatible)

## Instalación

### 1. Configurar Base de Datos

Crea una base de datos MySQL:

```sql
CREATE DATABASE techstore_db;
```

### 2. Configurar aplicación

Edita `src/main/resources/application.properties` y ajusta las credenciales de MySQL:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 3. Compilar y ejecutar

```bash
# Compilar
mvn clean install

# Ejecutar
mvn spring-boot:run
```

O usando el IDE (IntelliJ IDEA, Eclipse, VS Code).

## Estructura del Proyecto

```
backend-spring/
├── src/main/java/com/techstore/
│   ├── config/          # Configuraciones (Swagger, Security, etc.)
│   ├── controller/v1/   # Controladores REST (versión 1)
│   ├── dto/             # Data Transfer Objects
│   ├── model/           # Entidades JPA
│   ├── repository/       # Repositorios JPA
│   ├── security/        # Configuración de seguridad y JWT
│   └── service/         # Servicios de negocio
└── src/main/resources/
    └── application.properties
```

## Modelo de Datos

### Entidades

- **USUARIO**: Usuarios del sistema (Administrador, Vendedor, Cliente)
- **PRODUCTO**: Productos de la tienda
- **CATEGORIA**: Categorías de productos
- **BOLETA**: Órdenes de compra
- **DETALLE_BOLETA**: Detalles de cada orden

## Endpoints de la API

### Autenticación
- `POST /api/v1/auth/login` - Iniciar sesión
- `POST /api/v1/auth/register` - Registrar nuevo usuario

### Productos
- `GET /api/v1/productos` - Listar productos
- `GET /api/v1/productos/{id}` - Obtener producto
- `GET /api/v1/productos/buscar?q=query` - Buscar productos
- `GET /api/v1/productos/categoria/{id}` - Productos por categoría
- `GET /api/v1/productos/ofertas` - Productos en oferta
- `POST /api/v1/productos` - Crear producto (Admin/Vendedor)
- `PUT /api/v1/productos/{id}` - Actualizar producto (Admin/Vendedor)
- `DELETE /api/v1/productos/{id}` - Eliminar producto (Admin/Vendedor)

### Categorías
- `GET /api/v1/categorias` - Listar categorías
- `GET /api/v1/categorias/{id}` - Obtener categoría
- `POST /api/v1/categorias` - Crear categoría (Admin)
- `PUT /api/v1/categorias/{id}` - Actualizar categoría (Admin)
- `DELETE /api/v1/categorias/{id}` - Eliminar categoría (Admin)

### Boletas (Órdenes)
- `GET /api/v1/boletas` - Listar boletas (Admin/Vendedor)
- `GET /api/v1/boletas/{id}` - Obtener boleta
- `GET /api/v1/boletas/usuario/{id}` - Boletas de un usuario
- `POST /api/v1/boletas` - Crear boleta
- `PUT /api/v1/boletas/{id}/estado` - Actualizar estado (Admin/Vendedor)
- `DELETE /api/v1/boletas/{id}` - Eliminar boleta (Admin)

### Usuarios
- `GET /api/v1/usuarios` - Listar usuarios (Admin)
- `GET /api/v1/usuarios/{id}` - Obtener usuario (Admin)
- `POST /api/v1/usuarios` - Crear usuario (Admin)
- `PUT /api/v1/usuarios/{id}` - Actualizar usuario (Admin)
- `DELETE /api/v1/usuarios/{id}` - Eliminar usuario (Admin)

## Roles y Permisos

### ADMINISTRADOR
- Acceso total a todos los endpoints
- Gestión de usuarios, productos, categorías y boletas

### VENDEDOR
- Ver lista/detalle de productos
- Ver lista/detalle de boletas
- Crear/actualizar productos

### CLIENTE
- Ver productos y categorías
- Crear boletas (órdenes)
- Ver sus propias boletas

## Autenticación JWT

1. **Login**: `POST /api/v1/auth/login`
   ```json
   {
     "email": "admin@techstore.com",
     "password": "admin123"
   }
   ```

2. **Respuesta**:
   ```json
   {
     "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
     "type": "Bearer",
     "idUsuario": 1,
     "nombre": "Admin",
     "email": "admin@techstore.com",
     "rol": "ADMINISTRADOR"
   }
   ```

3. **Usar token**: Incluir en el header:
   ```
   Authorization: Bearer <token>
   ```

## Documentación Swagger

Una vez iniciado el servidor, accede a:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## Credenciales de Prueba

### Administrador
- Email: `admin@techstore.com`
- Password: `admin123`

### Vendedor
- Email: `vendedor@techstore.com`
- Password: `vendedor123`

### Cliente
- Email: `juan@example.com`
- Password: `user123`

## Configuración

### Variables de Entorno

Puedes usar variables de entorno o editar `application.properties`:

- `spring.datasource.url`: URL de la base de datos
- `spring.datasource.username`: Usuario de MySQL
- `spring.datasource.password`: Contraseña de MySQL
- `jwt.secret`: Secreto para JWT (cambiar en producción)
- `jwt.expiration`: Expiración del token en ms (86400000 = 24 horas)

## Desarrollo

### Ejecutar en modo desarrollo

```bash
mvn spring-boot:run
```

### Compilar para producción

```bash
mvn clean package
java -jar target/techstore-backend-1.0.0.jar
```

## Tecnologías

- **Spring Boot 3.2.0**
- **Spring Security** - Autenticación y autorización
- **Spring Data JPA** - Persistencia
- **MySQL** - Base de datos
- **JWT** - Tokens de autenticación
- **Swagger/OpenAPI** - Documentación
- **Lombok** - Reducción de código boilerplate
- **Maven** - Gestión de dependencias

## Próximos Pasos

- [ ] Agregar tests unitarios e integración
- [ ] Implementar paginación en listados
- [ ] Agregar filtros avanzados
- [ ] Implementar caché
- [ ] Agregar logging estructurado
- [ ] Configurar CI/CD


