# REST API Service - Java Spring Boot

Este proyecto implementa una API REST completa en Java usando Spring Boot para la gestión de personas.

## 🚀 Ejecución

### Prerrequisitos
- Java 11 o superior
- Maven 3.6+

### Compilar y ejecutar
```bash
cd java-examples/rest-service
mvn clean compile
mvn spring-boot:run
```

**Alternativa con exec plugin:**
```bash
mvn exec:java -Dexec.mainClass="com.example.rest.RestApplication"
```

### URLs importantes
- **API Base**: `http://localhost:8081/api/v1`
- **Swagger UI**: `http://localhost:8081/swagger-ui.html`
- **OpenAPI Docs**: `http://localhost:8081/api-docs`
- **Health Check**: `http://localhost:8081/actuator/health`

## 📋 Endpoints Disponibles

### 1. Obtener todas las personas
- **GET** `/api/v1/personas`
- **Parámetros**: 
  - `page` (opcional): Número de página (default: 0)
  - `size` (opcional): Tamaño de página (default: 10, max: 100)
  - `categoria` (opcional): Filtrar por categoría

**Ejemplo:**
```bash
curl -X GET "http://localhost:8081/api/v1/personas?page=0&size=5&categoria=empleado"
```

### 2. Obtener persona por ID
- **GET** `/api/v1/personas/{id}`

**Ejemplo:**
```bash
curl -X GET "http://localhost:8081/api/v1/personas/1"
```

### 3. Crear nueva persona
- **POST** `/api/v1/personas`
- **Content-Type**: `application/json`

**Ejemplo:**
```bash
curl -X POST "http://localhost:8081/api/v1/personas" \
  -H "Content-Type: application/json" \
  -d @create-persona.json
```

### 4. Actualizar persona
- **PUT** `/api/v1/personas/{id}`
- **Content-Type**: `application/json`

**Ejemplo:**
```bash
curl -X PUT "http://localhost:8081/api/v1/personas/1" \
  -H "Content-Type: application/json" \
  -d @update-persona.json
```

### 5. Eliminar persona
- **DELETE** `/api/v1/personas/{id}`

**Ejemplo:**
```bash
curl -X DELETE "http://localhost:8081/api/v1/personas/1"
```

### 6. Obtener estadísticas
- **GET** `/api/v1/personas/stats`

**Ejemplo:**
```bash
curl -X GET "http://localhost:8081/api/v1/personas/stats"
```

## 📊 Formato de Respuesta

Todas las respuestas seguirán este formato estándar:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": { /* datos de respuesta */ },
  "errors": null,
  "timestamp": "2024-02-09T10:30:00",
  "errorCode": null,
  "path": "/api/v1/personas"
}
```

### Respuesta Paginada
```json
{
  "success": true,
  "message": "Personas obtenidas exitosamente",
  "data": {
    "content": [ /* lista de personas */ ],
    "page": 0,
    "size": 10,
    "totalElements": 25,
    "totalPages": 3,
    "first": true,
    "last": false,
    "hasPrevious": false,
    "hasNext": true
  },
  "timestamp": "2024-02-09T10:30:00",
  "path": "/api/v1/personas"
}
```

## 🏗️ Estructura del Proyecto

```
src/main/java/com/example/rest/
├── RestApplication.java              # Aplicación principal Spring Boot
├── controller/
│   └── PersonaController.java        # Controlador REST
├── dto/
│   ├── CreatePersonaRequest.java     # DTO para crear persona
│   ├── UpdatePersonaRequest.java     # DTO para actualizar persona
│   ├── PersonaResponse.java          # DTO de respuesta
│   ├── DireccionDto.java            # DTO para dirección
│   ├── ApiResponse.java             # Respuesta estándar de API
│   └── PagedResponse.java           # Respuesta paginada
├── service/
│   ├── PersonaService.java          # Interfaz del servicio
│   └── impl/
│       └── PersonaServiceImpl.java   # Implementación del servicio
├── model/
│   ├── Persona.java                 # Modelo de dominio
│   ├── Direccion.java               # Modelo dirección
│   └── CategoriaType.java           # Enumeración categorías
├── repository/
│   └── PersonaRepository.java       # Repositorio de datos
└── exception/
    ├── GlobalExceptionHandler.java  # Manejo global de errores
    ├── ResourceNotFoundException.java
    └── DuplicateResourceException.java
```

## ✅ Datos de Prueba

El servidor incluye 7 personas de ejemplo:
1. Juan García López (empleado) - Madrid
2. María Rodríguez Martín (estudiante) - Barcelona
3. Carlos Sánchez Ruiz (autonomo) - Valencia
4. Ana Morales Fernández (jubilado) - Sevilla
5. Pedro López Castro (desempleado, inactivo) - Bilbao
6. Lucía Fernández Villa (empleado) - Madrid
7. Miguel Torres Ruiz (estudiante) - Salamanca

## 🧪 Testing con cURL

### Obtener todas las personas
```bash
curl -X GET "http://localhost:8081/api/v1/personas"
```

### Obtener personas paginadas
```bash
curl -X GET "http://localhost:8081/api/v1/personas?page=0&size=3"
```

### Filtrar por categoría
```bash
curl -X GET "http://localhost:8081/api/v1/personas?categoria=estudiante"
```

### Crear nueva persona
```bash
curl -X POST "http://localhost:8081/api/v1/personas" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laura",
    "apellidos": "Jiménez Morales",
    "edad": 28,
    "email": "laura.jimenez@example.com",
    "telefono": "+34 666 777 888",
    "fechaNacimiento": "1996-04-12",
    "categoria": "empleado",
    "direccion": {
      "calle": "Gran Vía",
      "numero": "200",
      "ciudad": "Madrid",
      "codigoPostal": "28013",
      "pais": "España"
    },
    "activo": true
  }'
```

### Obtener estadísticas
```bash
curl -X GET "http://localhost:8081/api/v1/personas/stats"
```

## 📱 Swagger UI

Accede a **http://localhost:8081/swagger-ui.html** para:
- **Explorar** todos los endpoints disponibles
- **Probar** las APIs directamente desde el navegador
- **Ver** documentación detallada de cada endpoint
- **Validar** formatos de datos entrada y salida

## 🚨 Códigos de Error

- **200** - OK: Operación exitosa
- **201** - Created: Recurso creado exitosamente
- **400** - Bad Request: Datos de entrada inválidos
- **404** - Not Found: Recurso no encontrado
- **409** - Conflict: Recurso ya existe (email duplicado)
- **500** - Internal Server Error: Error interno del servidor

### Códigos de Error Personalizados
- `VALIDATION_ERROR`: Error de validación de campos
- `CONSTRAINT_VIOLATION`: Violación de restricciones
- `INVALID_ARGUMENT`: Argumento inválido
- `ILLEGAL_STATE`: Estado inválido (ej: email duplicado)
- `TYPE_MISMATCH`: Error de conversión de tipos
- `RESOURCE_NOT_FOUND`: Recurso no encontrado
- `DUPLICATE_RESOURCE`: Recurso duplicado

## 🔧 Configuración

### Puerto del Servidor
Por defecto ejecuta en puerto **8081**. Para cambiar:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=9090
```

### Logs
- Los logs se muestran en consola
- Nivel DEBUG para el paquete `com.example.rest`
- Configuración en `application.properties`

## 📚 Tecnologías Utilizadas

- ✅ **Spring Boot 2.7.14**: Framework principal
- ✅ **Spring Web**: API REST
- ✅ **Spring Validation**: Validación de datos
- ✅ **Spring Actuator**: Métricas y health checks
- ✅ **Springdoc OpenAPI**: Documentación Swagger
- ✅ **Jackson**: Serialización JSON
- ✅ **SLF4J + Logback**: Sistema de logging

## 🎯 Características Implementadas

- ✅ **CRUD Completo**: Crear, leer, actualizar, eliminar
- ✅ **Paginación**: Soporte para grandes volúmenes de datos
- ✅ **Filtrado**: Por categoría y otros criterios
- ✅ **Validación**: Datos de entrada robusta
- ✅ **Manejo de Errores**: Respuestas consistentes
- ✅ **Documentación**: Swagger UI automática
- ✅ **CORS**: Configurado para desarrollo
- ✅ **Health Checks**: Monitoreo de aplicación
- ✅ **Logging**: Trazabilidad completa

## 💡 Próximas Mejoras

- 🔄 Base de datos real (PostgreSQL/MySQL)
- 🔄 Autenticación y autorización (JWT)
- 🔄 Cache con Redis
- 🔄 Tests unitarios y de integración
- 🔄 Métricas avanzadas con Micrometer
- 🔄 Rate limiting
- 🔄 Búsqueda full-text