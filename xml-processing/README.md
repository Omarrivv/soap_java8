# XML Processing Examples - Java

Este proyecto contiene ejemplos completos de procesamiento XML en Java usando diferentes tecnologías:
- **DOM** (Document Object Model)
- **SAX** (Simple API for XML)  
- **StAX** (Streaming API for XML)
- **JAXB** (Java Architecture for XML Binding)
- **Jackson XML** (XML Data Binding)
- **XSD Validation** (XML Schema Validation)
- **XSLT** (XML Stylesheet Language Transformations)

## 🚀 Ejecución Rápida

### Prerrequisitos
- Java 11 o superior
- Maven 3.6+

### Ejecutar todos los ejemplos
```bash
cd java-examples/xml-processing
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.xml.XMLProcessorMain"
```

**Alternativa:**
```bash
mvn clean compile exec:java
```

## 📚 Tecnologías Explicadas

### 1. DOM (Document Object Model)
**Archivo:** [`DOMProcessor.java`](src/main/java/com/example/xml/processor/DOMProcessor.java)

**¿Qué es?**
- Carga todo el documento XML en memoria como un árbol de objetos
- Permite navegación aleatoria y modificación del documento

**Ventajas:**
- ✅ Acceso aleatorio a cualquier parte del documento
- ✅ Fácil navegación y modificación
- ✅ Soporte completo para operaciones CRUD
- ✅ Ideal para documentos pequeños a medianos

**Desventajas:**
- ❌ Alto consumo de memoria (todo en RAM)
- ❌ Más lento para archivos grandes
- ❌ No adecuado para documentos muy grandes

**Cuándo usar:**
- Documentos XML pequeños-medianos (<50MB)
- Necesitas modificar el XML
- Requieres acceso aleatorio a diferentes partes
- Validación y transformación de documentos completos

### 2. SAX (Simple API for XML)
**Archivo:** [`SAXProcessor.java`](src/main/java/com/example/xml/processor/SAXProcessor.java)

**¿Qué es?**
- Parser basado en eventos que lee secuencialmente
- Dispara eventos cuando encuentra elementos, texto, etc.

**Ventajas:**
- ✅ Muy eficiente en memoria (streaming)
- ✅ Muy rápido para archivos grandes
- ✅ Ideal para procesamiento secuencial
- ✅ Bajo consumo de recursos

**Desventajas:**
- ❌ Solo lectura secuencial (no aleatorio)
- ❌ Más complejo de programar
- ❌ No permite modificación directa
- ❌ Difícil manejo de elementos anidados complejos

**Cuándo usar:**
- Archivos XML muy grandes (>100MB)
- Solo necesitas leer/extraer información
- Procesamiento en tiempo real o streaming
- Recursos de memoria limitados

### 3. StAX (Streaming API for XML)
**Archivo:** [`StAXProcessor.java`](src/main/java/com/example/xml/processor/StAXProcessor.java)

**¿Qué es?**
- API de streaming que combina lo mejor de DOM y SAX
- Permite tanto lectura como escritura
- Control pull-based (tu controlas cuándo leer)

**Ventajas:**
- ✅ Control completo del parsing
- ✅ Eficiente en memoria como SAX
- ✅ Más fácil que SAX de programar
- ✅ Soporte para lectura Y escritura
- ✅ Bidireccional (forward/backward)

**Desventajas:**
- ❌ Más verboso que DOM
- ❌ Requiere manejo manual del estado
- ❌ Curva de aprendizaje

**Cuándo usar:**
- Balance entre rendimiento y facilidad
- Necesitas escribir XML dinámicamente  
- Procesamiento de archivos grandes con control preciso
- Aplicaciones de streaming avanzadas

### 4. JAXB (Java Architecture for XML Binding)
**Archivo:** [`JAXBProcessor.java`](src/main/java/com/example/xml/processor/JAXBProcessor.java)

**¿Qué es?**
- Binding automático entre objetos Java y XML
- Usa anotaciones para mapear clases a elementos XML

**Ventajas:**
- ✅ Muy fácil de usar
- ✅ Type-safe (tipado fuerte)
- ✅ Automático (menos código)
- ✅ Excelente para POJOs
- ✅ Validación automática

**Desventajas:**
- ❌ Requiere clases anotadas
- ❌ Menos control sobre formato XML
- ❌ Puede ser rígido para estructuras complejas
- ❌ Curva de aprendizaje para anotaciones

**Cuándo usar:**
- Trabajas con objetos Java bien definidos
- Quieres código simple y mantenible
- XML con estructura predecible
- Aplicaciones empresariales con POJOs

### 5. Jackson XML
**Archivo:** [`JacksonXMLProcessor.java`](src/main/java/com/example/xml/processor/JacksonXMLProcessor.java)

**¿Qué es?**
- Procesamiento XML usando las mismas anotaciones de Jackson JSON
- Popular en aplicaciones REST/Spring

**Ventajas:**
- ✅ Familiar si usas Jackson JSON
- ✅ Flexible y configurable
- ✅ Buen rendimiento
- ✅ Integración con Spring Boot
- ✅ Menos verboso que JAXB

**Desventajas:**
- ❌ Limitaciones con namespaces complejos
- ❌ Menos control que JAXB sobre XML
- ❌ Algunas características XML no soportadas

**Cuándo usar:**
- Ya usas Jackson en tu proyecto
- Aplicaciones REST que necesitan XML
- Balance entre simplicidad y funcionalidad
- Integración con Spring Framework

### 6. XSD Validation
**Archivo:** [`XMLValidator.java`](src/main/java/com/example/xml/processor/XMLValidator.java)

**¿Qué es?**
- Validación de documentos XML contra un esquema XSD
- Asegura que el XML cumple estructura y restricciones

**Ventajas:**
- ✅ Garantiza integridad de datos
- ✅ Validación completa de tipos y restricciones
- ✅ Mensajes de error detallados
- ✅ Estándar W3C

**Desventajas:**
- ❌ Requiere esquema XSD definido
- ❌ Overhead de procesamiento
- ❌ Puede ser complejo para esquemas grandes

**Cuándo usar:**
- Datos críticos que requieren validación
- Integración entre sistemas
- APIs que consumen XML
- Procesamiento de datos empresariales

### 7. XSLT Transformations
**Archivo:** [`XSLTProcessor.java`](src/main/java/com/example/xml/processor/XSLTProcessor.java)

**¿Qué es?**
- Transformación de XML a otros formatos (HTML, texto, XML)
- Usa plantillas para definir la transformación

**Ventajas:**
- ✅ Transformaciones poderosas y flexibles
- ✅ Separación de datos y presentación
- ✅ Reutilizable para diferentes formatos
- ✅ Estándar W3C

**Desventajas:**
- ❌ XSLT es un lenguaje complejo
- ❌ Curva de aprendizaje empinada
- ❌ Debugging puede ser difícil

**Cuándo usar:**
- Generar reportes desde XML
- Convertir entre formatos XML
- Transformar XML para presentación web
- Procesamiento de documentos complejos

## 🏗️ Estructura del Proyecto

```
xml-processing/
├── pom.xml                           # Configuración Maven
├── README.md                         # Esta documentación
└── src/main/
    ├── java/com/example/xml/
    │   ├── XMLProcessorMain.java     # Clase principal - ejecuta todos los ejemplos
    │   └── processor/
    │       ├── DOMProcessor.java     # Procesamiento con DOM
    │       ├── SAXProcessor.java     # Procesamiento con SAX  
    │       ├── StAXProcessor.java    # Procesamiento con StAX
    │       ├── JAXBProcessor.java    # Binding con JAXB
    │       ├── JacksonXMLProcessor.java # Procesamiento con Jackson XML
    │       ├── XMLValidator.java     # Validación con XSD
    │       └── XSLTProcessor.java    # Transformaciones XSLT
    └── resources/
        ├── xml/
        │   └── personas.xml          # Archivo XML de ejemplo
        └── xsd/
            └── persona.xsd           # Esquema XSD para validación
```

## 📋 Datos de Ejemplo

El proyecto incluye un archivo XML con 5 personas de ejemplo que demuestra:

- ✅ **Elementos complejos**: personas con direcciones anidadas
- ✅ **Atributos**: ID de persona y total de personas
- ✅ **Tipos de datos**: enteros, fechas, booleanos, enumeraciones
- ✅ **Namespaces**: uso correcto de XML namespaces
- ✅ **Validación**: cumple completamente con el esquema XSD

### Ejemplo de datos:
```xml
<personas xmlns="http://example.com/persona" total="5">
    <persona id="1">
        <nombre>Juan</nombre>
        <apellidos>García López</apellidos>
        <edad>30</edad>
        <email>juan.garcia@example.com</email>
        <categoria>empleado</categoria>
        <direccion>
            <ciudad>Madrid</ciudad>
            <pais>España</pais>
        </direccion>
        <activo>true</activo>
    </persona>
    <!-- ... más personas -->
</personas>
```

## 🧪 Ejemplos de Ejecución

### Ejecutar procesador específico
Puedes comentar/descomentar líneas en [`XMLProcessorMain.java`](src/main/java/com/example/xml/XMLProcessorMain.java) para ejecutar solo ejemplos específicos:

```java
// Solo ejecutar DOM
DOMProcessor domProcessor = new DOMProcessor();
domProcessor.processXML();
```

### Salida esperada
Cada procesador muestra:
- ✅ **Información de parsing**: cómo lee el XML
- ✅ **Datos procesados**: información extraída 
- ✅ **Estadísticas**: conteos por categoría, edad, etc.
- ✅ **Modificaciones**: agregar/editar datos
- ✅ **Salida generada**: XML/HTML/texto resultante

### Ejemplo de log:
```
=== Iniciando ejemplos de procesamiento XML ===

1. PROCESAMIENTO CON DOM
----------------------------------------
Procesando XML con DOM...
XML parseado exitosamente
Navegando estructura del documento:
Persona 1: Juan García López (30 años, email: juan.garcia@example.com)
  Dirección: Calle Mayor 123 - 28013 Madrid (España)
...
DOM completado

2. PROCESAMIENTO CON SAX
----------------------------------------
...
```

## 🔧 Personalización

### Agregar tus propios datos XML
1. Modifica [`personas.xml`](src/main/resources/xml/personas.xml)
2. Asegúrate de que cumple con el esquema [`persona.xsd`](src/main/resources/xsd/persona.xsd)
3. Ejecuta los ejemplos para ver tu data procesada

### Crear nuevos procesadores
1. Implementa una nueva clase en `processor/`
2. Agrega el método `processXML()` 
3. Invócala desde [`XMLProcessorMain.java`](src/main/java/com/example/xml/XMLProcessorMain.java)

### Modificar XSD
1. Edita [`persona.xsd`](src/main/resources/xsd/persona.xsd) para cambiar validaciones
2. El validator mostrará errores si el XML no cumple el nuevo esquema

### Personalizar XSLT
1. Modifica las plantillas en [`XSLTProcessor.java`](src/main/java/com/example/xml/processor/XSLTProcessor.java)
2. Cambia la salida HTML/texto según tus necesidades

## 🚨 Manejo de Errores

Cada procesador incluye manejo robusto de errores:

- ✅ **Archivos no encontrados**
- ✅ **XML mal formado**  
- ✅ **Errores de parsing**
- ✅ **Violaciones de esquema**
- ✅ **Problemas de memoria**
- ✅ **Errores de transformación**

Los errores se registran usando SLF4J con detalles completos.

## 📊 Comparación de Rendimiento

| Tecnología | Memoria | Velocidad | Facilidad | Flexibilidad | Uso Recomendado |
|------------|---------|-----------|-----------|-------------|------------------|
| **DOM**    | Alta    | Media     | Alta      | Alta        | XML pequeños, modificaciones |
| **SAX**    | Baja    | Alta      | Baja      | Media       | XML grandes, solo lectura |
| **StAX**   | Baja    | Alta      | Media     | Alta        | Balance rendimiento/control |
| **JAXB**   | Media   | Media     | Alta      | Media       | POJOs, aplicaciones enterprise |
| **Jackson**| Media   | Media     | Alta      | Media       | Integración Spring, REST APIs |

## 🔍 Logging y Debug

El proyecto usa **SLF4J + Logback** para logging detallado:

- `DEBUG`: Detalles internos de parsing
- `INFO`: Progreso y resultados principales  
- `WARN`: Advertencias no críticas
- `ERROR`: Errores que requieren atención

Para cambiar el nivel de logging, modifica las propiedades en `application.properties`.

## 🌟 Mejores Prácticas

### ✅ DOM
- Usa para archivos < 50MB
- Siempre llama a `normalize()` después de parsing
- Maneja excepciones de memoria adecuadamente

### ✅ SAX  
- Perfecto para archivos > 100MB
- Mantén el estado en variables de instancia
- Usa StringBuilder para contenido de texto

### ✅ StAX
- Balance ideal para la mayoría de casos
- Usa cursor API para mejor rendimiento
- Usa iterator API para código más limpio

### ✅ JAXB
- Define equals() y hashCode() en tus clases
- Usa @XmlAccessType.FIELD para simplicidad
- Maneja namespaces correctamente

### ✅ Jackson XML
- Combina con Jackson JSON para APIs REST
- Usa @JsonProperty para control de nombres
- Configura ObjectMapper para casos específicos

### ✅ Validación XSD
- Siempre valida XML de fuentes externas
- Cachea schemas para mejor rendimiento
- Proporciona mensajes de error útiles

### ✅ XSLT
- Separa lógica de transformación del código Java
- Reutiliza transformers cuando sea posible
- Usa parámetros para plantillas reutilizables

## 📚 Recursos Adicionales

- **XML Processing in Java**: [Oracle Tutorial](https://docs.oracle.com/javase/tutorial/jaxp/)
- **JAXB Documentation**: [Jakarta EE](https://jakarta.ee/specifications/xml-binding/)
- **Jackson XML**: [FasterXML Wiki](https://github.com/FasterXML/jackson-dataformat-xml)
- **W3C XML Standards**: [W3C XML](https://www.w3.org/XML/)

## 🐛 Solución de Problemas

### XML mal formado
```
ERROR - Error durante parsing: Content is not allowed in prolog
```
**Solución:** Verificar encoding, BOM, caracteres especiales

### Memoria insuficiente (DOM)
```
ERROR - OutOfMemoryError: Java heap space
```
**Solución:** Usar SAX/StAX o aumentar heap (-Xmx2g)

### Namespace no reconocido  
```
ERROR - Namespace URI not bound to prefix
```
**Solución:** Configurar parser como namespace-aware

### JAXB unmarshalling error
```
ERROR - UnmarshalException: unexpected element
```
**Solución:** Verificar anotaciones JAXB y estructura XML

---

## 🎯 Conclusión

Este proyecto te proporciona ejemplos completos y prácticos de **TODAS** las tecnologías importantes para procesamiento XML en Java. Cada ejemplo está documentado y listo para usar en proyectos reales.

**¿Nuevo en XML?** Comienza con **JAXB** para simplicidad
**¿Archivos grandes?** Usa **SAX** para máximo rendimiento  
**¿Balance?** **StAX** ofrece control y eficiencia
**¿Spring/REST?** **Jackson XML** se integra perfectamente
**¿Validación crítica?** **XSD Validator** asegura integridad
**¿Transformaciones?** **XSLT** es la herramienta estándar

¡Ejecuta los ejemplos y experimenta con diferentes tecnologías para ver cuál funciona mejor para tu caso de uso específico!