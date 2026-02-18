# SOAP Web Service - Java

Este proyecto implementa un servicio web SOAP completo en Java usando JAX-WS para la gestión de personas.

## 🚀 Ejecución

### Prerrequisitos
- Java 11 o superior
- Maven 3.6+

### Compilar y ejecutar
```bash
cd java-examples/soap-service
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.soap.SoapApplication"
```

### URLs importantes
- **Servicio SOAP**: `http://localhost:8080/soap/PersonaService`
- **WSDL**: `http://localhost:8080/soap/PersonaService?wsdl`

## 📋 Operaciones Disponibles

### 1. GetPersona
Obtiene una persona por su ID.

**Petición SOAP:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/" 
               xmlns:per="http://www.example.com/persona/service">
  <soap:Header/>
  <soap:Body>
    <per:GetPersona>
      <personaId>1</personaId>
    </per:GetPersona>
  </soap:Body>
</soap:Envelope>
```

### 2. CreatePersona
Crea una nueva persona.

**Usar archivo:** `soap-request-create.xml`

### 3. UpdatePersona
Actualiza una persona existente (similar a CreatePersona pero con ID existente).

### 4. DeletePersona
Elimina una persona por ID.

### 5. GetAllPersonas
Obtiene todas las personas con paginación opcional.

### 6. GetPersonasByCategoria
Busca personas por categoría (estudiante, empleado, jubilado, desempleado, autonomo).

## 🧪 Pruebas con cURL

### Obtener persona por ID
```bash
curl -X POST \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"http://www.example.com/persona/service/GetPersona\"" \
  -d @soap-request-get.xml \
  http://localhost:8080/soap/PersonaService
```

### Crear nueva persona
```bash
curl -X POST \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"http://www.example.com/persona/service/CreatePersona\"" \
  -d @soap-request-create.xml \
  http://localhost:8080/soap/PersonaService
```

## 🏗️ Estructura del Proyecto

```
src/main/java/com/example/soap/
├── SoapApplication.java           # Aplicación principal
├── model/
│   ├── Persona.java              # Modelo de datos
│   ├── Direccion.java            # Modelo dirección
│   └── CategoriaType.java        # Enumeración categorías
├── service/
│   ├── PersonaService.java       # Interfaz del servicio
│   ├── PersonaServiceException.java # Excepción personalizada
│   └── impl/
│       └── PersonaServiceImpl.java # Implementación del servicio
├── repository/
│   └── PersonaRepository.java    # Repositorio de datos
└── util/
    └── ValidationUtils.java      # Utilidades de validación
```

## 🔧 Herramientas Recomendadas

- **SoapUI**: Cliente gráfico para probar servicios SOAP
- **Postman**: También soporta SOAP
- **Browser**: Ver WSDL en `http://localhost:8080/soap/PersonaService?wsdl`

## ✅ Datos de Prueba

El servidor incluye 5 personas de ejemplo:
1. Juan García López (empleado)
2. María Rodríguez Martín (estudiante)
3. Carlos Sánchez Ruiz (autonomo)
4. Ana Morales Fernández (jubilado)
5. Pedro López Castro (desempleado)

## 🚨 Manejo de Errores

El servicio retorna faults SOAP con códigos de error específicos:
- `PERSONA_NOT_FOUND`: Persona no encontrada
- `PERSONA_ALREADY_EXISTS`: Ya existe una persona con ese email
- `INVALID_DATA`: Datos de entrada inválidos
- `VALIDATION_ERROR`: Error de validación
- `DATABASE_ERROR`: Error interno

## 📚 Conceptos Implementados

- ✅ **JAX-WS**: Framework para servicios SOAP
- ✅ **JAX-B**: Binding XML-Java
- ✅ **WSDL**: Descripción del servicio
- ✅ **Fault Handling**: Manejo de errores SOAP
- ✅ **Data Validation**: Validación de datos
- ✅ **Repository Pattern**: Patrón repositorio
- ✅ **Logging**: Sistema de logs con SLF4J