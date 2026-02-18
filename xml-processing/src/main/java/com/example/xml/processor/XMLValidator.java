package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Validador XML usando XSD Schema
 * 
 * Permite validar documentos XML contra un esquema XSD para asegurar
 * que cumplen con la estructura y restricciones definidas.
 */
public class XMLValidator {
    
    private static final Logger logger = LoggerFactory.getLogger(XMLValidator.class);
    
    public void validateXML() throws Exception {
        logger.info("Validando XML contra esquema XSD...");
        
        // 1. Validar XML válido
        validateValidXML();
        
        // 2. Validar XML inválido
        validateInvalidXML();
        
        // 3. Demostrar diferentes tipos de errores
        demonstrateValidationErrors();
        
        logger.info("Validación XSD completada");
    }
    
    private void validateValidXML() throws Exception {
        logger.info("=== Validando XML válido ===");
        
        Schema schema = loadSchema();
        Validator validator = schema.newValidator();
        
        // Configurar error handler personalizado
        ValidationErrorHandler errorHandler = new ValidationErrorHandler();
        validator.setErrorHandler(errorHandler);
        
        // Validar archivo personas.xml
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        StreamSource xmlSource = new StreamSource(xmlStream);
        
        try {
            validator.validate(xmlSource);
            logger.info("✓ XML es válido según el esquema XSD");
            
            if (!errorHandler.getWarnings().isEmpty()) {
                logger.warn("Advertencias encontradas durante la validación:");
                errorHandler.getWarnings().forEach(warning -> 
                    logger.warn("  - {}", warning));
            }
            
        } catch (SAXException e) {
            logger.error("✗ XML es inválido: {}", e.getMessage());
            
            if (!errorHandler.getErrors().isEmpty()) {
                logger.error("Errores de validación:");
                errorHandler.getErrors().forEach(error -> 
                    logger.error("  - {}", error));
            }
        } finally {
            xmlStream.close();
        }
    }
    
    private void validateInvalidXML() throws Exception {
        logger.info("=== Validando XML inválido ===");
        
        // Crear XML inválido para demostrar validación
        String invalidXML = """
            <?xml version="1.0" encoding="UTF-8"?>
            <personas xmlns="http://example.com/persona"
                      xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                      xsi:schemaLocation="http://example.com/persona persona.xsd"
                      total="1">
                <persona id="abc"> <!-- ID debe ser numérico -->
                    <nombre></nombre> <!-- Nombre vacío, debe tener al menos 2 caracteres -->
                    <apellidos>García</apellidos>
                    <edad>-5</edad> <!-- Edad negativa, debe ser 0-150 -->
                    <email>correo-invalido</email> <!-- Email sin formato válido -->
                    <telefono>123</telefono> <!-- Teléfono sin formato válido -->
                    <fechaNacimiento>fecha-invalida</fechaNacimiento> <!-- Fecha inválida -->
                    <categoria>trabajador</categoria> <!-- Categoría no válida -->
                    <direccion>
                        <calle>Calle Test</calle>
                        <numero>123</numero>
                        <ciudad>Madrid</ciudad>
                        <codigoPostal>1234</codigoPostal> <!-- CP debe tener 5 dígitos -->
                        <pais>México</pais> <!-- País no está en la enumeración -->
                    </direccion>
                    <activo>maybe</activo> <!-- Boolean inválido -->
                </persona>
            </personas>
            """;
        
        Schema schema = loadSchema();
        Validator validator = schema.newValidator();
        ValidationErrorHandler errorHandler = new ValidationErrorHandler();
        validator.setErrorHandler(errorHandler);
        
        try {
            validator.validate(new StreamSource(new StringReader(invalidXML)));
            logger.info("✓ XML inesperadamente válido");
            
        } catch (SAXException e) {
            logger.info("✗ XML correctamente identificado como inválido");
            logger.info("Error principal: {}", e.getMessage());
            
            logger.info("Todos los errores de validación encontrados:");
            errorHandler.getErrors().forEach(error -> 
                logger.info("  - {}", error));
        }
    }
    
    private void demonstrateValidationErrors() throws Exception {
        logger.info("=== Demostrando diferentes tipos de errores ===");
        
        Schema schema = loadSchema();
        
        // Error de elemento faltante
        validateXMLFragment(schema, "Error - Elemento requerido faltante", """
            <personas xmlns="http://example.com/persona" total="1">
                <persona id="1">
                    <nombre>Juan</nombre>
                    <!-- apellidos faltante -->
                    <edad>30</edad>
                    <email>juan@example.com</email>
                    <fechaNacimiento>1993-05-15</fechaNacimiento>
                    <categoria>empleado</categoria>
                </persona>
            </personas>
            """);
        
        // Error de tipo de datos
        validateXMLFragment(schema, "Error - Tipo de datos incorrecto", """
            <personas xmlns="http://example.com/persona" total="1">
                <persona id="1">
                    <nombre>Juan</nombre>
                    <apellidos>García</apellidos>
                    <edad>treinta</edad> <!-- Debe ser número -->
                    <email>juan@example.com</email>
                    <fechaNacimiento>1993-05-15</fechaNacimiento>
                    <categoria>empleado</categoria>
                    <direccion>
                        <calle>Test</calle>
                        <numero>123</numero>
                        <ciudad>Madrid</ciudad>
                        <codigoPostal>28013</codigoPostal>
                        <pais>España</pais>
                    </direccion>
                </persona>
            </personas>
            """);
        
        // Error de restricción de patrón
        validateXMLFragment(schema, "Error - Violación de patrón regex", """
            <personas xmlns="http://example.com/persona" total="1">
                <persona id="1">
                    <nombre>Juan123</nombre> <!-- Contiene números -->
                    <apellidos>García</apellidos>
                    <edad>30</edad>
                    <email>juan@example.com</email>
                    <fechaNacimiento>1993-05-15</fechaNacimiento>
                    <categoria>empleado</categoria>
                    <direccion>
                        <calle>Test</calle>
                        <numero>123</numero>
                        <ciudad>Madrid</ciudad>
                        <codigoPostal>28013</codigoPostal>
                        <pais>España</pais>
                    </direccion>
                </persona>
            </personas>
            """);
        
        // Error de enumeración
        validateXMLFragment(schema, "Error - Valor no válido en enumeración", """
            <personas xmlns="http://example.com/persona" total="1">
                <persona id="1">
                    <nombre>Juan</nombre>
                    <apellidos>García</apellidos>
                    <edad>30</edad>
                    <email>juan@example.com</email>
                    <fechaNacimiento>1993-05-15</fechaNacimiento>
                    <categoria>freelance</categoria> <!-- No está en la enumeración -->
                    <direccion>
                        <calle>Test</calle>
                        <numero>123</numero>
                        <ciudad>Madrid</ciudad>
                        <codigoPostal>28013</codigoPostal>
                        <pais>España</pais>
                    </direccion>
                </persona>
            </personas>
            """);
    }
    
    private void validateXMLFragment(Schema schema, String testName, String xmlFragment) {
        logger.info("--- {} ---", testName);
        
        Validator validator = schema.newValidator();
        ValidationErrorHandler errorHandler = new ValidationErrorHandler();
        validator.setErrorHandler(errorHandler);
        
        try {
            String completeXML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + xmlFragment;
            validator.validate(new StreamSource(new StringReader(completeXML)));
            logger.info("✓ Fragmento válido (inesperado)");
            
        } catch (Exception e) {
            logger.info("✗ Fragmento inválido (esperado)");
            logger.info("  Error: {}", e.getMessage());
            
            if (!errorHandler.getErrors().isEmpty()) {
                logger.info("  Detalles:");
                errorHandler.getErrors().stream()
                    .limit(2) // Mostrar solo primeros 2 errores
                    .forEach(error -> logger.info("    - {}", error));
            }
        }
    }
    
    private Schema loadSchema() throws Exception {
        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        
        InputStream xsdStream = getClass().getClassLoader().getResourceAsStream("xsd/persona.xsd");
        if (xsdStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo XSD persona.xsd");
        }
        
        StreamSource xsdSource = new StreamSource(xsdStream);
        Schema schema = schemaFactory.newSchema(xsdSource);
        
        logger.debug("Esquema XSD cargado exitosamente");
        return schema;
    }
    
    /**
     * Error handler personalizado para capturar todos los errores de validación
     */
    private static class ValidationErrorHandler implements ErrorHandler {
        
        private final List<String> warnings = new ArrayList<>();
        private final List<String> errors = new ArrayList<>();
        private final List<String> fatalErrors = new ArrayList<>();
        
        @Override
        public void warning(SAXParseException exception) throws SAXException {
            String message = String.format("Línea %d: %s", 
                                          exception.getLineNumber(), 
                                          exception.getMessage());
            warnings.add(message);
        }
        
        @Override
        public void error(SAXParseException exception) throws SAXException {
            String message = String.format("Línea %d: %s", 
                                          exception.getLineNumber(), 
                                          exception.getMessage());
            errors.add(message);
        }
        
        @Override
        public void fatalError(SAXParseException exception) throws SAXException {
            String message = String.format("Línea %d: %s", 
                                          exception.getLineNumber(), 
                                          exception.getMessage());
            fatalErrors.add(message);
            throw exception; // Los errores fatales deben propagarse
        }
        
        public List<String> getWarnings() { return warnings; }
        public List<String> getErrors() { return errors; }
        public List<String> getFatalErrors() { return fatalErrors; }
    }
}