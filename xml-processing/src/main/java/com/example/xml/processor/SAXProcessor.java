package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Procesador XML usando SAX (Simple API for XML)
 * 
 * SAX es un parser basado en eventos que lee el XML secuencialmente.
 * Ventajas: Bajo consumo de memoria, muy rápido, ideal para archivos grandes
 * Desventajas: Solo lectura secuencial, no permite navegación aleatoria, más complejo
 */
public class SAXProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(SAXProcessor.class);
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con SAX...");
        
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setNamespaceAware(true);
        
        SAXParser saxParser = factory.newSAXParser();
        PersonasSAXHandler handler = new PersonasSAXHandler();
        
        // Parsear el archivo usando InputStream
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        if (xmlStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo XML personas.xml");
        }
        
        saxParser.parse(xmlStream, handler);
        xmlStream.close();
        
        // Mostrar resultados
        logger.info("Procesamiento SAX completado");
        logger.info("Total de personas procesadas: {}", handler.getPersonas().size());
        logger.info("Estadísticas por categoría: {}", handler.getEstadisticasPorCategoria());
    }
    
    /**
     * Handler personalizado para procesar eventos SAX
     */
    private static class PersonasSAXHandler extends DefaultHandler {
        
        private static final Logger logger = LoggerFactory.getLogger(PersonasSAXHandler.class);
        
        private List<PersonaInfo> personas = new ArrayList<>();
        private PersonaInfo personaActual;
        private DireccionInfo direccionActual;
        private StringBuilder contenidoActual = new StringBuilder();
        private String elementoActual;
        private int totalPersonas = 0;
        private int estudiantesCount = 0;
        private int empleadosCount = 0;
        private int autonomosCount = 0;
        private int jubiladosCount = 0;
        private int desempleadosCount = 0;
        
        @Override
        public void startDocument() throws SAXException {
            logger.info("Iniciando procesamiento SAX del documento");
        }
        
        @Override
        public void endDocument() throws SAXException {
            logger.info("Finalizando procesamiento SAX del documento");
            logger.info("Resumen final: {} personas procesadas", totalPersonas);
        }
        
        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
            elementoActual = localName;
            contenidoActual.setLength(0); // Limpiar buffer
            
            if ("personas".equals(localName)) {
                String total = attributes.getValue("total");
                if (total != null) {
                    logger.info("Documento contiene {} personas según atributo", total);
                }
            } else if ("persona".equals(localName)) {
                personaActual = new PersonaInfo();
                String id = attributes.getValue("id");
                if (id != null) {
                    personaActual.id = Integer.parseInt(id);
                }
                logger.debug("Iniciando procesamiento de persona ID: {}", personaActual.id);
            } else if ("direccion".equals(localName)) {
                direccionActual = new DireccionInfo();
            }
        }
        
        @Override
        public void characters(char[] ch, int start, int length) throws SAXException {
            contenidoActual.append(ch, start, length);
        }
        
        @Override
        public void endElement(String uri, String localName, String qName) throws SAXException {
            String contenido = contenidoActual.toString().trim();
            
            if ("persona".equals(localName)) {
                // Finalizar persona actual
                if (personaActual != null) {
                    personaActual.direccion = direccionActual;
                    personas.add(personaActual);
                    totalPersonas++;
                    
                    // Contar por categoría
                    contarPorCategoria(personaActual.categoria);
                    
                    logger.info("Persona procesada: {} {} ({} años) - {} en {}",
                               personaActual.nombre, personaActual.apellidos, 
                               personaActual.edad, personaActual.categoria,
                               direccionActual != null ? direccionActual.ciudad : "Sin ciudad");
                    
                    personaActual = null;
                    direccionActual = null;
                }
            } else if ("direccion".equals(localName)) {
                // No hacer nada, la dirección se asigna al finalizar persona
            } else if (personaActual != null) {
                // Asignar contenido a campos de persona
                asignarCampoPersona(localName, contenido);
            } else if (direccionActual != null) {
                // Asignar contenido a campos de dirección
                asignarCampoDireccion(localName, contenido);
            }
        }
        
        private void asignarCampoPersona(String campo, String valor) {
            switch (campo) {
                case "nombre": personaActual.nombre = valor; break;
                case "apellidos": personaActual.apellidos = valor; break;
                case "edad": 
                    try { 
                        personaActual.edad = Integer.parseInt(valor); 
                    } catch (NumberFormatException e) { 
                        logger.warn("Error parseando edad: {}", valor); 
                    } 
                    break;
                case "email": personaActual.email = valor; break;
                case "telefono": personaActual.telefono = valor; break;
                case "fechaNacimiento": personaActual.fechaNacimiento = valor; break;
                case "categoria": personaActual.categoria = valor; break;
                case "activo": personaActual.activo = Boolean.parseBoolean(valor); break;
            }
        }
        
        private void asignarCampoDireccion(String campo, String valor) {
            if (direccionActual != null) {
                switch (campo) {
                    case "calle": direccionActual.calle = valor; break;
                    case "numero": direccionActual.numero = valor; break;
                    case "ciudad": direccionActual.ciudad = valor; break;
                    case "codigoPostal": direccionActual.codigoPostal = valor; break;
                    case "pais": direccionActual.pais = valor; break;
                }
            }
        }
        
        private void contarPorCategoria(String categoria) {
            if (categoria != null) {
                switch (categoria) {
                    case "estudiante": estudiantesCount++; break;
                    case "empleado": empleadosCount++; break;
                    case "autonomo": autonomosCount++; break;
                    case "jubilado": jubiladosCount++; break;
                    case "desempleado": desempleadosCount++; break;
                }
            }
        }
        
        @Override
        public void warning(SAXParseException e) throws SAXException {
            logger.warn("Warning durante parsing SAX: {} en línea {}", e.getMessage(), e.getLineNumber());
        }
        
        @Override
        public void error(SAXParseException e) throws SAXException {
            logger.error("Error durante parsing SAX: {} en línea {}", e.getMessage(), e.getLineNumber());
        }
        
        @Override
        public void fatalError(SAXParseException e) throws SAXException {
            logger.error("Error fatal durante parsing SAX: {} en línea {}", e.getMessage(), e.getLineNumber());
            throw e;
        }
        
        // Getters para acceder a los resultados
        public List<PersonaInfo> getPersonas() {
            return personas;
        }
        
        public String getEstadisticasPorCategoria() {
            return String.format("estudiantes=%d, empleados=%d, autonomos=%d, jubilados=%d, desempleados=%d",
                                estudiantesCount, empleadosCount, autonomosCount, jubiladosCount, desempleadosCount);
        }
    }
    
    // Clases auxiliares para almacenar información
    private static class PersonaInfo {
        int id;
        String nombre;
        String apellidos;
        int edad;
        String email;
        String telefono;
        String fechaNacimiento;
        String categoria;
        boolean activo;
        DireccionInfo direccion;
    }
    
    private static class DireccionInfo {
        String calle;
        String numero;
        String ciudad;
        String codigoPostal;
        String pais;
    }
}