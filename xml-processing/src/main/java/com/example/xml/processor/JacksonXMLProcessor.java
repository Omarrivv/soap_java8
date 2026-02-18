package com.example.xml.processor;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Procesador XML usando Jackson XML
 * 
 * Jackson XML permite procesar XML usando las mismas anotaciones que Jackson JSON.
 * Ventajas: Familiar si ya usas Jackson, flexible, buen rendimiento
 * Desventajas: Menos control que JAXB sobre formato XML, algunas limitaciones con namespaces
 */
public class JacksonXMLProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(JacksonXMLProcessor.class);
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con Jackson XML...");
        
        // 1. Leer XML y convertir a objetos
        PersonasWrapper personas = readXMLToObjects();
        
        // 2. Procesar objetos
        processPersonasObjects(personas);
        
        // 3. Modificar datos
        modifyPersonasObjects(personas);
        
        // 4. Escribir objetos a XML
        writeObjectsToXML(personas);
        
        logger.info("Procesamiento Jackson XML completado");
    }
    
    private PersonasWrapper readXMLToObjects() throws IOException {
        logger.info("=== Leyendo XML con Jackson ===");
        
        XmlMapper xmlMapper = new XmlMapper();
        // Configurar para ignorar propiedades desconocidas como xsi:schemaLocation
        xmlMapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        PersonasWrapper personas = xmlMapper.readValue(inputStream, PersonasWrapper.class);
        
        logger.info("XML leído exitosamente. Personas cargadas: {}", 
                   personas.getPersonas().size());
        
        return personas;
    }
    
    private void processPersonasObjects(PersonasWrapper personasWrapper) {
        logger.info("=== Procesando objetos con Jackson ===");
        
        List<PersonaJackson> personas = personasWrapper.getPersonas();
        logger.info("Total de personas: {}", personasWrapper.getTotal());
        
        for (PersonaJackson persona : personas) {
            logger.info("Persona {}: {} {} ({} años)",
                       persona.getId(), 
                       persona.getNombre(),
                       persona.getApellidos(),
                       persona.getEdad());
            
            logger.info("  Email: {}, Categoría: {}, Activo: {}",
                       persona.getEmail(),
                       persona.getCategoria(),
                       persona.getActivo());
            
            if (persona.getDireccion() != null) {
                DireccionJackson dir = persona.getDireccion();
                logger.info("  Dirección: {} {} - {} {} ({})",
                           dir.getCalle(), dir.getNumero(),
                           dir.getCodigoPostal(), dir.getCiudad(), dir.getPais());
            }
        }
        
        // Análisis de datos
        analyzePersonasData(personas);
    }
    
    private void analyzePersonasData(List<PersonaJackson> personas) {
        logger.info("=== Análisis de datos con Jackson ===");
        
        // Estadísticas por categoría
        long empleados = personas.stream()
                .filter(p -> "empleado".equals(p.getCategoria()))
                .count();
        long estudiantes = personas.stream()
                .filter(p -> "estudiante".equals(p.getCategoria()))
                .count();
        long autonomos = personas.stream()
                .filter(p -> "autonomo".equals(p.getCategoria()))
                .count();
        long jubilados = personas.stream()
                .filter(p -> "jubilado".equals(p.getCategoria()))
                .count();
        long desempleados = personas.stream()
                .filter(p -> "desempleado".equals(p.getCategoria()))
                .count();
        
        logger.info("Distribución por categoría:");
        logger.info("  - Empleados: {}", empleados);
        logger.info("  - Estudiantes: {}", estudiantes);
        logger.info("  - Autónomos: {}", autonomos);
        logger.info("  - Jubilados: {}", jubilados);
        logger.info("  - Desempleados: {}", desempleados);
        
        // Estadísticas por edad
        double edadPromedio = personas.stream()
                .mapToInt(PersonaJackson::getEdad)
                .average()
                .orElse(0.0);
        
        int edadMinima = personas.stream()
                .mapToInt(PersonaJackson::getEdad)
                .min()
                .orElse(0);
        
        int edadMaxima = personas.stream()
                .mapToInt(PersonaJackson::getEdad)
                .max()
                .orElse(0);
        
        logger.info("Estadísticas de edad:");
        logger.info("  - Promedio: {:.1f} años", edadPromedio);
        logger.info("  - Mínima: {} años", edadMinima);
        logger.info("  - Máxima: {} años", edadMaxima);
        
        // Estadísticas por ciudad
        logger.info("Distribución por ciudad:");
        personas.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    p -> p.getDireccion() != null ? p.getDireccion().getCiudad() : "Sin ciudad",
                    java.util.stream.Collectors.counting()))
                .forEach((ciudad, count) -> logger.info("  - {}: {}", ciudad, count));
    }
    
    private void modifyPersonasObjects(PersonasWrapper personasWrapper) {
        logger.info("=== Modificando objetos con Jackson ===");
        
        List<PersonaJackson> personas = personasWrapper.getPersonas();
        
        // Agregar nueva persona
        PersonaJackson nuevaPersona = new PersonaJackson();
        nuevaPersona.setId(personas.size() + 1);
        nuevaPersona.setNombre("Alejandro");
        nuevaPersona.setApellidos("Ruiz Mendoza");
        nuevaPersona.setEdad(33);
        nuevaPersona.setEmail("alejandro.ruiz@example.com");
        nuevaPersona.setTelefono("+34 699 111 222");
        nuevaPersona.setFechaNacimiento("1990-08-15");
        nuevaPersona.setCategoria("empleado");
        nuevaPersona.setActivo(true);
        
        // Dirección
        DireccionJackson direccion = new DireccionJackson();
        direccion.setCalle("Plaza Mayor");
        direccion.setNumero("15");
        direccion.setCiudad("Salamanca");
        direccion.setCodigoPostal("37002");
        direccion.setPais("España");
        nuevaPersona.setDireccion(direccion);
        
        personas.add(nuevaPersona);
        personasWrapper.setTotal(personas.size());
        
        logger.info("Nueva persona agregada: {} {}", 
                   nuevaPersona.getNombre(), nuevaPersona.getApellidos());
        logger.info("Total actualizado: {}", personasWrapper.getTotal());
        
        // Activar todas las personas inactivas
        long inactivas = personas.stream()
                .filter(p -> !p.getActivo())
                .peek(p -> {
                    logger.info("Activando persona: {} {}", p.getNombre(), p.getApellidos());
                    p.setActivo(true);
                })
                .count();
        
        if (inactivas > 0) {
            logger.info("Se activaron {} personas que estaban inactivas", inactivas);
        }
    }
    
    private void writeObjectsToXML(PersonasWrapper personas) throws Exception {
        logger.info("=== Escribiendo XML con Jackson ===");
        
        XmlMapper xmlMapper = new XmlMapper();
        // Configurar para ignorar propiedades desconocidas
        xmlMapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        // Configurar para formato legible
        xmlMapper.writerWithDefaultPrettyPrinter();
        
        String xmlResult = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(personas);
        
        logger.info("XML generado con Jackson:");
        String[] lines = xmlResult.split("\n");
        for (int i = 0; i < Math.min(20, lines.length); i++) {
            logger.info("  {}", lines[i]);
        }
        if (lines.length > 20) {
            logger.info("  ... ({} líneas más)", lines.length - 20);
        }
    }
    
    // ========================= CLASES JACKSON =========================
    
    @JacksonXmlRootElement(localName = "personas")
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties(ignoreUnknown = true)
    public static class PersonasWrapper {
        
        @JacksonXmlProperty(localName = "persona")
        @JacksonXmlElementWrapper(useWrapping = false)
        private List<PersonaJackson> personas = new ArrayList<>();
        
        @JacksonXmlProperty(isAttribute = true)
        private Integer total;
        
        // Getters y setters
        public List<PersonaJackson> getPersonas() { return personas; }
        public void setPersonas(List<PersonaJackson> personas) { this.personas = personas; }
        public Integer getTotal() { return total; }
        public void setTotal(Integer total) { this.total = total; }
    }
    
    public static class PersonaJackson {
        
        @JacksonXmlProperty(isAttribute = true)
        private Integer id;
        
        private String nombre;
        private String apellidos;
        private Integer edad;
        private String email;
        private String telefono;
        private String fechaNacimiento;
        private String categoria;
        private Boolean activo;
        private DireccionJackson direccion;
        
        // Getters y setters
        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        
        public String getApellidos() { return apellidos; }
        public void setApellidos(String apellidos) { this.apellidos = apellidos; }
        
        public Integer getEdad() { return edad; }
        public void setEdad(Integer edad) { this.edad = edad; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        
        public String getFechaNacimiento() { return fechaNacimiento; }
        public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
        
        public String getCategoria() { return categoria; }
        public void setCategoria(String categoria) { this.categoria = categoria; }
        
        public Boolean getActivo() { return activo; }
        public void setActivo(Boolean activo) { this.activo = activo; }
        
        public DireccionJackson getDireccion() { return direccion; }
        public void setDireccion(DireccionJackson direccion) { this.direccion = direccion; }
    }
    
    public static class DireccionJackson {
        
        private String calle;
        private String numero;
        private String ciudad;
        private String codigoPostal;
        private String pais;
        
        // Getters y setters
        public String getCalle() { return calle; }
        public void setCalle(String calle) { this.calle = calle; }
        
        public String getNumero() { return numero; }
        public void setNumero(String numero) { this.numero = numero; }
        
        public String getCiudad() { return ciudad; }
        public void setCiudad(String ciudad) { this.ciudad = ciudad; }
        
        public String getCodigoPostal() { return codigoPostal; }
        public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }
        
        public String getPais() { return pais; }
        public void setPais(String pais) { this.pais = pais; }
    }
}