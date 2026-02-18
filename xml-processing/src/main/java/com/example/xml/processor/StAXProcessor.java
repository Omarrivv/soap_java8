package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.stream.*;
import javax.xml.stream.events.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Procesador XML usando StAX (Streaming API for XML)
 * 
 * StAX proporciona una API de streaming que permite tanto lectura como escritura.
 * Ventajas: Control completo sobre el parsing, eficiente en memoria, bidireccional
 * Desventajas: Más verboso que SAX, requiere manejo manual del estado
 */
public class StAXProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(StAXProcessor.class);
    private static final String NAMESPACE_URI = "http://example.com/persona";
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con StAX...");
        
        // 1. Lectura con XMLStreamReader (Cursor API)
        processWithStreamReader();
        
        // 2. Lectura con XMLEventReader (Iterator API)  
        processWithEventReader();
        
        // 3. Escritura con XMLStreamWriter
        writeXMLWithStreamWriter();
        
        logger.info("Procesamiento StAX completado");
    }
    
    /**
     * Procesamiento usando XMLStreamReader (Cursor API)
     * Más eficiente, API de bajo nivel
     */
    private void processWithStreamReader() throws Exception {
        logger.info("=== Procesando con XMLStreamReader ===");
        
        XMLInputFactory factory = XMLInputFactory.newInstance();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        
        XMLStreamReader reader = factory.createXMLStreamReader(inputStream, "UTF-8");
        
        int personaCount = 0;
        String currentElement = null;
        StringBuilder textContent = new StringBuilder();
        Map<String, String> personaData = new HashMap<>();
        Map<String, String> direccionData = new HashMap<>();
        boolean inDireccion = false;
        
        try {
            while (reader.hasNext()) {
                int eventType = reader.next();
                
                switch (eventType) {
                    case XMLStreamConstants.START_DOCUMENT:
                        logger.info("Iniciando lectura del documento XML");
                        break;
                        
                    case XMLStreamConstants.START_ELEMENT:
                        String localName = reader.getLocalName();
                        currentElement = localName;
                        textContent.setLength(0);
                        
                        if ("personas".equals(localName)) {
                            String total = reader.getAttributeValue(null, "total");
                            logger.info("Documento con {} personas", total);
                            
                        } else if ("persona".equals(localName)) {
                            String id = reader.getAttributeValue(null, "id");
                            personaData.clear();
                            personaData.put("id", id);
                            logger.debug("Iniciando persona ID: {}", id);
                            
                        } else if ("direccion".equals(localName)) {
                            inDireccion = true;
                            direccionData.clear();
                        }
                        break;
                        
                    case XMLStreamConstants.CHARACTERS:
                        if (reader.isWhiteSpace()) {
                            break; // Ignorar espacios en blanco
                        }
                        textContent.append(reader.getText());
                        break;
                        
                    case XMLStreamConstants.END_ELEMENT:
                        String endElement = reader.getLocalName();
                        String content = textContent.toString().trim();
                        
                        if ("persona".equals(endElement)) {
                            // Completar procesamiento de persona
                            personaCount++;
                            logPersonaInfo(personaData, direccionData);
                            inDireccion = false;
                            
                        } else if ("direccion".equals(endElement)) {
                            inDireccion = false;
                            
                        } else if (!content.isEmpty()) {
                            if (inDireccion) {
                                direccionData.put(endElement, content);
                            } else {
                                personaData.put(endElement, content);
                            }
                        }
                        
                        textContent.setLength(0);
                        break;
                        
                    case XMLStreamConstants.END_DOCUMENT:
                        logger.info("Finalizando lectura. Total personas procesadas: {}", personaCount);
                        break;
                }
            }
        } finally {
            reader.close();
            inputStream.close();
        }
    }
    
    /**
     * Procesamiento usando XMLEventReader (Iterator API)
     * Más orientado a objetos, easier de usar
     */
    private void processWithEventReader() throws Exception {
        logger.info("=== Procesando con XMLEventReader ===");
        
        XMLInputFactory factory = XMLInputFactory.newInstance();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        
        XMLEventReader eventReader = factory.createXMLEventReader(inputStream, "UTF-8");
        
        int personaCount = 0;
        Map<String, Integer> categorias = new HashMap<>();
        
        try {
            while (eventReader.hasNext()) {
                XMLEvent event = eventReader.nextEvent();
                
                if (event.isStartElement()) {
                    StartElement startElement = event.asStartElement();
                    String elementName = startElement.getName().getLocalPart();
                    
                    if ("persona".equals(elementName)) {
                        // Procesar una persona completa
                        PersonaData persona = processPersonaEvent(eventReader);
                        personaCount++;
                        
                        logger.info("Persona {}: {} {} - {} en {}",
                                   persona.id, persona.nombre, persona.apellidos,
                                   persona.categoria, persona.direccion.ciudad);
                        
                        // Contar categorías
                        categorias.merge(persona.categoria, 1, Integer::sum);
                    }
                }
            }
            
            logger.info("Event Reader - Total personas: {}", personaCount);
            logger.info("Distribución por categorías: {}", categorias);
            
        } finally {
            eventReader.close();
            inputStream.close();
        }
    }
    
    /**
     * Procesa una persona completa usando el event reader
     */
    private PersonaData processPersonaEvent(XMLEventReader eventReader) throws XMLStreamException {
        PersonaData persona = new PersonaData();
        DireccionData direccion = new DireccionData();
        
        boolean inDireccion = false;
        String currentElement = null;
        
        while (eventReader.hasNext()) {
            XMLEvent event = eventReader.nextEvent();
            
            if (event.isStartElement()) {
                StartElement startElement = event.asStartElement();
                currentElement = startElement.getName().getLocalPart();
                
                if ("persona".equals(currentElement)) {
                    // Obtener atributo ID
                    Attribute idAttr = startElement.getAttributeByName(new javax.xml.namespace.QName("id"));
                    if (idAttr != null) {
                        persona.id = Integer.parseInt(idAttr.getValue());
                    }
                } else if ("direccion".equals(currentElement)) {
                    inDireccion = true;
                }
                
            } else if (event.isCharacters()) {
                Characters characters = event.asCharacters();
                if (!characters.isWhiteSpace() && currentElement != null) {
                    String content = characters.getData().trim();
                    if (!content.isEmpty()) {
                        assignValue(persona, direccion, currentElement, content, inDireccion);
                    }
                }
                
            } else if (event.isEndElement()) {
                EndElement endElement = event.asEndElement();
                String elementName = endElement.getName().getLocalPart();
                
                if ("persona".equals(elementName)) {
                    persona.direccion = direccion;
                    break; // Persona completa
                } else if ("direccion".equals(elementName)) {
                    inDireccion = false;
                }
                currentElement = null;
            }
        }
        
        return persona;
    }
    
    /**
     * Escritura de XML usando XMLStreamWriter
     */
    private void writeXMLWithStreamWriter() throws Exception {
        logger.info("=== Escribiendo XML con XMLStreamWriter ===");
        
        StringWriter stringWriter = new StringWriter();
        XMLOutputFactory outputFactory = XMLOutputFactory.newInstance();
        XMLStreamWriter writer = outputFactory.createXMLStreamWriter(stringWriter);
        
        try {
            // Escribir documento XML
            writer.writeStartDocument("UTF-8", "1.0");
            writer.writeCharacters("\n");
            
            // Elemento raíz con namespace
            writer.writeStartElement("", "personas", NAMESPACE_URI);
            writer.writeNamespace("", NAMESPACE_URI);
            writer.writeNamespace("xsi", "http://www.w3.org/2001/XMLSchema-instance");
            writer.writeAttribute("http://www.w3.org/2001/XMLSchema-instance", 
                                "schemaLocation", 
                                NAMESPACE_URI + " persona.xsd");
            writer.writeAttribute("total", "2");
            writer.writeCharacters("\n  ");
            
            // Primera persona
            writePersona(writer, "1", "Ana", "Pérez González", "28", "ana.perez@example.com",
                        "+34 666 111 222", "1995-06-15", "empleado", "true",
                        "Calle Nueva", "50", "Madrid", "28015", "España");
            
            // Segunda persona
            writePersona(writer, "2", "Roberto", "Martín Silva", "32", "roberto.martin@example.com",
                        "+34 677 222 333", "1991-11-20", "autonomo", "true",
                        "Avenida Principal", "100", "Valencia", "46003", "España");
            
            writer.writeCharacters("\n");
            writer.writeEndElement(); // personas
            writer.writeEndDocument();
            
        } finally {
            writer.close();
        }
        
        // Mostrar resultado
        String xmlResult = stringWriter.toString();
        logger.info("XML generado:");
        String[] lines = xmlResult.split("\n");
        for (String line : lines) {
            logger.info("  {}", line);
        }
    }
    
    private void writePersona(XMLStreamWriter writer, String id, String nombre, String apellidos,
                             String edad, String email, String telefono, String fechaNacimiento,
                             String categoria, String activo, String calle, String numero,
                             String ciudad, String codigoPostal, String pais) throws XMLStreamException {
        
        writer.writeStartElement(NAMESPACE_URI, "persona");
        writer.writeAttribute("id", id);
        writer.writeCharacters("\n    ");
        
        writeElement(writer, "nombre", nombre);
        writeElement(writer, "apellidos", apellidos);
        writeElement(writer, "edad", edad);
        writeElement(writer, "email", email);
        writeElement(writer, "telefono", telefono);
        writeElement(writer, "fechaNacimiento", fechaNacimiento);
        writeElement(writer, "categoria", categoria);
        
        // Dirección
        writer.writeStartElement(NAMESPACE_URI, "direccion");
        writer.writeCharacters("\n      ");
        writeElement(writer, "calle", calle);
        writeElement(writer, "numero", numero);
        writeElement(writer, "ciudad", ciudad);
        writeElement(writer, "codigoPostal", codigoPostal);
        writeElement(writer, "pais", pais);
        writer.writeCharacters("\n    ");
        writer.writeEndElement(); // direccion
        writer.writeCharacters("\n    ");
        
        writeElement(writer, "activo", activo);
        writer.writeCharacters("\n  ");
        writer.writeEndElement(); // persona
        writer.writeCharacters("\n  ");
    }
    
    private void writeElement(XMLStreamWriter writer, String name, String value) throws XMLStreamException {
        writer.writeStartElement(NAMESPACE_URI, name);
        writer.writeCharacters(value);
        writer.writeEndElement();
        writer.writeCharacters("\n    ");
    }
    
    // Métodos auxiliares
    private void logPersonaInfo(Map<String, String> persona, Map<String, String> direccion) {
        logger.info("StreamReader - Persona {}: {} {} ({} años) - {} en {}",
                   persona.get("id"), persona.get("nombre"), persona.get("apellidos"),
                   persona.get("edad"), persona.get("categoria"), 
                   direccion.get("ciudad"));
    }
    
    private void assignValue(PersonaData persona, DireccionData direccion, String element, 
                           String value, boolean inDireccion) {
        if (inDireccion) {
            switch (element) {
                case "calle": direccion.calle = value; break;
                case "numero": direccion.numero = value; break;
                case "ciudad": direccion.ciudad = value; break;
                case "codigoPostal": direccion.codigoPostal = value; break;
                case "pais": direccion.pais = value; break;
            }
        } else {
            switch (element) {
                case "nombre": persona.nombre = value; break;
                case "apellidos": persona.apellidos = value; break;
                case "edad": persona.edad = Integer.parseInt(value); break;
                case "email": persona.email = value; break;
                case "telefono": persona.telefono = value; break;
                case "fechaNacimiento": persona.fechaNacimiento = value; break;
                case "categoria": persona.categoria = value; break;
                case "activo": persona.activo = Boolean.parseBoolean(value); break;
            }
        }
    }
    
    // Clases de datos
    private static class PersonaData {
        int id;
        String nombre;
        String apellidos;
        int edad;
        String email;
        String telefono;
        String fechaNacimiento;
        String categoria;
        boolean activo;
        DireccionData direccion;
    }
    
    private static class DireccionData {
        String calle;
        String numero;
        String ciudad;
        String codigoPostal;
        String pais;
    }
}