package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Procesador XML usando DOM (Document Object Model)
 * 
 * DOM carga todo el documento XML en memoria como un árbol de objetos.
 * Ventajas: Acceso aleatorio, modificación fácil, navegación bidireccional
 * Desventajas: Alto consumo de memoria, más lento para archivos grandes
 */
public class DOMProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(DOMProcessor.class);
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con DOM...");
        
        // 1. Leer y parsear XML
        Document document = parseXML();
        
        // 2. Navegar por el documento
        navigateDocument(document);
        
        // 3. Buscar elementos específicos
        searchElements(document);
        
        // 4. Modificar el documento
        modifyDocument(document);
        
        // 5. Escribir XML modificado
        writeXML(document);
        
        logger.info("Procesamiento DOM completado");
    }
    
    private Document parseXML() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true); // Importante para namespaces
        
        DocumentBuilder builder = factory.newDocumentBuilder();
        
        // Cargar desde classpath usando InputStream
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        if (xmlStream == null) {
            throw new RuntimeException("No se pudo encontrar el archivo XML personas.xml");
        }
        
        Document document = builder.parse(xmlStream);
        xmlStream.close();
        
        // Normalizar el documento (opcional pero recomendado)
        document.getDocumentElement().normalize();
        
        logger.info("XML parseado exitosamente");
        return document;
    }
    
    private void navigateDocument(Document document) {
        logger.info("Navegando estructura del documento:");
        
        Element root = document.getDocumentElement();
        logger.info("Elemento raíz: {} (namespace: {})", root.getTagName(), root.getNamespaceURI());
        
        // Obtener atributo total
        String total = root.getAttribute("total");
        logger.info("Total de personas: {}", total);
        
        // Obtener todas las personas
        NodeList personas = document.getElementsByTagNameNS("http://example.com/persona", "persona");
        logger.info("Número de personas encontradas: {}", personas.getLength());
        
        // Iterar sobre las personas
        for (int i = 0; i < personas.getLength(); i++) {
            Element persona = (Element) personas.item(i);
            String id = persona.getAttribute("id");
            String nombre = getElementText(persona, "nombre");
            String apellidos = getElementText(persona, "apellidos");
            String edad = getElementText(persona, "edad");
            String email = getElementText(persona, "email");
            String categoria = getElementText(persona, "categoria");
            
            logger.info("Persona {}: {} {} ({} años, email: {}, categoría: {})", 
                       id, nombre, apellidos, edad, email, categoria);
            
            // Información de dirección
            NodeList direcciones = persona.getElementsByTagNameNS("http://example.com/persona", "direccion");
            if (direcciones.getLength() > 0) {
                Element direccion = (Element) direcciones.item(0);
                String calle = getElementText(direccion, "calle");
                String numero = getElementText(direccion, "numero");
                String ciudad = getElementText(direccion, "ciudad");
                String codigoPostal = getElementText(direccion, "codigoPostal");
                String pais = getElementText(direccion, "pais");
                
                logger.info("  Dirección: {} {} - {} {} ({})", 
                           calle, numero, codigoPostal, ciudad, pais);
            }
        }
    }
    
    private void searchElements(Document document) {
        logger.info("Buscando elementos específicos:");
        
        // Buscar personas por categoría "estudiante"
        List<Element> estudiantes = new ArrayList<>();
        NodeList personas = document.getElementsByTagNameNS("http://example.com/persona", "persona");
        
        for (int i = 0; i < personas.getLength(); i++) {
            Element persona = (Element) personas.item(i);
            String categoria = getElementText(persona, "categoria");
            
            if ("estudiante".equals(categoria)) {
                estudiantes.add(persona);
            }
        }
        
        logger.info("Estudiantes encontrados: {}", estudiantes.size());
        for (Element estudiante : estudiantes) {
            String nombre = getElementText(estudiante, "nombre");
            String apellidos = getElementText(estudiante, "apellidos");
            logger.info("  - {} {}", nombre, apellidos);
        }
        
        // Buscar personas inactivas
        List<Element> inactivas = new ArrayList<>();
        for (int i = 0; i < personas.getLength(); i++) {
            Element persona = (Element) personas.item(i);
            String activo = getElementText(persona, "activo");
            
            if ("false".equals(activo)) {
                inactivas.add(persona);
            }
        }
        
        logger.info("Personas inactivas: {}", inactivas.size());
        for (Element inactiva : inactivas) {
            String nombre = getElementText(inactiva, "nombre");
            String apellidos = getElementText(inactiva, "apellidos");
            logger.info("  - {} {}", nombre, apellidos);
        }
    }
    
    private void modifyDocument(Document document) {
        logger.info("Modificando documento:");
        
        // Agregar nueva persona
        Element root = document.getDocumentElement();
        Element nuevaPersona = document.createElementNS("http://example.com/persona", "persona");
        nuevaPersona.setAttribute("id", "6");
        
        // Crear elementos hijos
        appendChild(document, nuevaPersona, "nombre", "Lucía");
        appendChild(document, nuevaPersona, "apellidos", "Fernández Villa");
        appendChild(document, nuevaPersona, "edad", "29");
        appendChild(document, nuevaPersona, "email", "lucia.fernandez@example.com");
        appendChild(document, nuevaPersona, "telefono", "+34 655 678 901");
        appendChild(document, nuevaPersona, "fechaNacimiento", "1994-03-10");
        appendChild(document, nuevaPersona, "categoria", "empleado");
        appendChild(document, nuevaPersona, "activo", "true");
        
        // Agregar dirección
        Element direccion = document.createElementNS("http://example.com/persona", "direccion");
        appendChild(document, direccion, "calle", "Calle del Prado");
        appendChild(document, direccion, "numero", "25");
        appendChild(document, direccion, "ciudad", "Madrid");
        appendChild(document, direccion, "codigoPostal", "28014");
        appendChild(document, direccion, "pais", "España");
        nuevaPersona.appendChild(direccion);
        
        root.appendChild(nuevaPersona);
        
        // Actualizar atributo total
        int newTotal = Integer.parseInt(root.getAttribute("total")) + 1;
        root.setAttribute("total", String.valueOf(newTotal));
        
        logger.info("Nueva persona agregada. Total actualizado a: {}", newTotal);
    }
    
    private void writeXML(Document document) throws Exception {
        logger.info("Escribiendo XML modificado:");
        
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        
        // Configurar formato de salida
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        
        DOMSource source = new DOMSource(document);
        
        // Escribir a String para mostrar en log
        StringWriter stringWriter = new StringWriter();
        StreamResult stringResult = new StreamResult(stringWriter);
        transformer.transform(source, stringResult);
        
        // Mostrar solo las primeras líneas para no saturar el log
        String xmlString = stringWriter.toString();
        String[] lines = xmlString.split("\n");
        logger.info("XML modificado (primeras 10 líneas):");
        for (int i = 0; i < Math.min(10, lines.length); i++) {
            logger.info("  {}", lines[i]);
        }
        if (lines.length > 10) {
            logger.info("  ... ({} líneas más)", lines.length - 10);
        }
    }
    
    // Métodos auxiliares
    private String getElementText(Element parent, String tagName) {
        NodeList nodeList = parent.getElementsByTagNameNS("http://example.com/persona", tagName);
        if (nodeList.getLength() > 0) {
            Node node = nodeList.item(0);
            return node.getTextContent();
        }
        return "";
    }
    
    private void appendChild(Document document, Element parent, String tagName, String textContent) {
        Element child = document.createElementNS("http://example.com/persona", tagName);
        child.setTextContent(textContent);
        parent.appendChild(child);
    }
}