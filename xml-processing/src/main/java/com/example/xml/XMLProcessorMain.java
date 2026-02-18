package com.example.xml;

import com.example.xml.processor.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase principal para demostrar diferentes técnicas de procesamiento XML en Java
 */
public class XMLProcessorMain {
    
    private static final Logger logger = LoggerFactory.getLogger(XMLProcessorMain.class);
    
    public static void main(String[] args) {
        logger.info("=== Iniciando ejemplos de procesamiento XML ===");
        
        try {
            // 1. Procesamiento con DOM (Document Object Model)
            logger.info("\n1. PROCESAMIENTO CON DOM");
            logger.info("----------------------------------------");
            DOMProcessor domProcessor = new DOMProcessor();
            domProcessor.processXML();
            
            // 2. Procesamiento con SAX (Simple API for XML)
            logger.info("\n2. PROCESAMIENTO CON SAX");
            logger.info("----------------------------------------");
            SAXProcessor saxProcessor = new SAXProcessor();
            saxProcessor.processXML();
            
            // 3. Procesamiento con StAX (Streaming API for XML)
            logger.info("\n3. PROCESAMIENTO CON STAX");
            logger.info("----------------------------------------");
            StAXProcessor staxProcessor = new StAXProcessor();
            staxProcessor.processXML();
            
            // 4. Binding con JAXB (Java Architecture for XML Binding)
            logger.info("\n4. BINDING CON JAXB");
            logger.info("----------------------------------------");
            JAXBProcessor jaxbProcessor = new JAXBProcessor();
            jaxbProcessor.processXML();
            
            // 5. Procesamiento con Jackson XML
            logger.info("\n5. PROCESAMIENTO CON JACKSON XML");
            logger.info("----------------------------------------");
            JacksonXMLProcessor jacksonProcessor = new JacksonXMLProcessor();
            jacksonProcessor.processXML();
            
            // 6. Validación con XSD
            logger.info("\n6. VALIDACIÓN CON XSD");
            logger.info("----------------------------------------");
            XMLValidator validator = new XMLValidator();
            validator.validateXML();
            
            // 7. Transformación XSLT
            logger.info("\n7. TRANSFORMACIÓN XSLT");
            logger.info("----------------------------------------");
            XSLTProcessor xsltProcessor = new XSLTProcessor();
            xsltProcessor.processXML();
            
            logger.info("\n=== Ejemplos completados exitosamente ===");
            
        } catch (Exception e) {
            logger.error("Error durante el procesamiento: ", e);
            System.exit(1);
        }
    }
}