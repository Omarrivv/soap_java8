package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.XMLConstants;
import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;

/**
 * Procesador XSLT para transformar XML
 * 
 * XSLT permite transformar documentos XML a otros formatos (XML, HTML, texto).
 * Útil para generar reportes, convertir formatos, y presentar datos.
 */
public class XSLTProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(XSLTProcessor.class);
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con XSLT...");
        
        // 1. Crear plantilla XSLT
        String xsltTemplate = createXSLTTemplate();
        
        // 2. Transformar XML a HTML
        transformToHTML(xsltTemplate);
        
        // 3. Transformar XML a texto plano
        transformToText();
        
        // 4. Transformar XML a XML simplificado
        transformToSimplifiedXML();
        
        logger.info("Procesamiento XSLT completado");
    }
    
    private String createXSLTTemplate() {
        logger.info("=== Creando plantilla XSLT ===");
        
        String xsltTemplate = """
            <?xml version="1.0" encoding="UTF-8"?>
            <xsl:stylesheet version="1.0" 
                            xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                            xmlns:p="http://example.com/persona">
                            
                <xsl:output method="html" encoding="UTF-8" indent="yes"/>
                
                <xsl:template match="/">
                    <html>
                        <head>
                            <title>Reporte de Personas</title>
                            <style>
                                body { font-family: Arial, sans-serif; margin: 20px; }
                                h1 { color: #333; }
                                table { border-collapse: collapse; width: 100%; margin: 20px 0; }
                                th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
                                th { background-color: #f2f2f2; font-weight: bold; }
                                .empleado { background-color: #e8f5e8; }
                                .estudiante { background-color: #e8f0ff; }
                                .autonomo { background-color: #fff8e8; }
                                .jubilado { background-color: #f0e8ff; }
                                .desempleado { background-color: #ffe8e8; }
                                .inactivo { opacity: 0.6; }
                                .stats { background-color: #f9f9f9; padding: 15px; margin: 20px 0; border-radius: 5px; }
                            </style>
                        </head>
                        <body>
                            <h1>📋 Reporte de Personas</h1>
                            
                            <div class="stats">
                                <h2>📊 Estadísticas Generales</h2>
                                <p><strong>Total de personas:</strong> <xsl:value-of select="count(//p:persona)"/></p>
                                <p><strong>Personas activas:</strong> <xsl:value-of select="count(//p:persona[p:activo='true'])"/></p>
                                <p><strong>Personas inactivas:</strong> <xsl:value-of select="count(//p:persona[p:activo='false'])"/></p>
                                
                                <h3>Por Categoría:</h3>
                                <ul>
                                    <li>👨‍💼 Empleados: <xsl:value-of select="count(//p:persona[p:categoria='empleado'])"/></li>
                                    <li>🎓 Estudiantes: <xsl:value-of select="count(//p:persona[p:categoria='estudiante'])"/></li>
                                    <li>💼 Autónomos: <xsl:value-of select="count(//p:persona[p:categoria='autonomo'])"/></li>
                                    <li>🏖️ Jubilados: <xsl:value-of select="count(//p:persona[p:categoria='jubilado'])"/></li>
                                    <li>🔍 Desempleados: <xsl:value-of select="count(//p:persona[p:categoria='desempleado'])"/></li>
                                </ul>
                            </div>
                            
                            <h2>👥 Lista de Personas</h2>
                            <table>
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Nombre Completo</th>
                                        <th>Edad</th>
                                        <th>Email</th>
                                        <th>Teléfono</th>
                                        <th>Categoría</th>
                                        <th>Ciudad</th>
                                        <th>Estado</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <xsl:for-each select="//p:persona">
                                        <xsl:sort select="p:apellidos" order="ascending"/>
                                        <tr>
                                            <xsl:attribute name="class">
                                                <xsl:value-of select="p:categoria"/>
                                                <xsl:if test="p:activo='false'"> inactivo</xsl:if>
                                            </xsl:attribute>
                                            
                                            <td><xsl:value-of select="@id"/></td>
                                            <td>
                                                <strong><xsl:value-of select="p:nombre"/></strong>
                                                <xsl:text> </xsl:text>
                                                <xsl:value-of select="p:apellidos"/>
                                            </td>
                                            <td><xsl:value-of select="p:edad"/> años</td>
                                            <td>
                                                <a href="mailto:{p:email}">
                                                    <xsl:value-of select="p:email"/>
                                                </a>
                                            </td>
                                            <td><xsl:value-of select="p:telefono"/></td>
                                            <td>
                                                <xsl:choose>
                                                    <xsl:when test="p:categoria='empleado'">👨‍💼 Empleado</xsl:when>
                                                    <xsl:when test="p:categoria='estudiante'">🎓 Estudiante</xsl:when>
                                                    <xsl:when test="p:categoria='autonomo'">💼 Autónomo</xsl:when>
                                                    <xsl:when test="p:categoria='jubilado'">🏖️ Jubilado</xsl:when>
                                                    <xsl:when test="p:categoria='desempleado'">🔍 Desempleado</xsl:when>
                                                    <xsl:otherwise><xsl:value-of select="p:categoria"/></xsl:otherwise>
                                                </xsl:choose>
                                            </td>
                                            <td>
                                                <xsl:value-of select="p:direccion/p:ciudad"/>,
                                                <xsl:text> </xsl:text>
                                                <xsl:value-of select="p:direccion/p:pais"/>
                                            </td>
                                            <td>
                                                <xsl:choose>
                                                    <xsl:when test="p:activo='true'">✅ Activo</xsl:when>
                                                    <xsl:otherwise>❌ Inactivo</xsl:otherwise>
                                                </xsl:choose>
                                            </td>
                                        </tr>
                                    </xsl:for-each>
                                </tbody>
                            </table>
                            
                            <div class="stats">
                                <h2>📅 Información Adicional</h2>
                                <p>Reporte generado automáticamente</p>
                                <p>Ordenado por apellidos</p>
                            </div>
                        </body>
                    </html>
                </xsl:template>
                
            </xsl:stylesheet>
            """;
            
        logger.info("Plantilla XSLT para HTML creada");
        return xsltTemplate;
    }
    
    private void transformToHTML(String xsltTemplate) throws Exception {
        logger.info("=== Transformando XML a HTML ===");
        
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer(
            new StreamSource(new StringReader(xsltTemplate)));
        
        // Configurar parámetros
        transformer.setOutputProperty(OutputKeys.METHOD, "html");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        
        // Cargar XML fuente
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        StreamSource xmlSource = new StreamSource(xmlStream);
        
        // Transformar a String para mostrar
        StringWriter htmlWriter = new StringWriter();
        StreamResult htmlResult = new StreamResult(htmlWriter);
        
        transformer.transform(xmlSource, htmlResult);
        
        String htmlOutput = htmlWriter.toString();
        logger.info("Transformación a HTML completada ({} caracteres)", htmlOutput.length());
        
        // Mostrar primeras líneas del HTML generado
        String[] lines = htmlOutput.split("\n");
        logger.info("HTML generado (primeras 15 líneas):");
        for (int i = 0; i < Math.min(15, lines.length); i++) {
            logger.info("  {}", lines[i]);
        }
        if (lines.length > 15) {
            logger.info("  ... ({} líneas más)", lines.length - 15);
        }
        
        xmlStream.close();
    }
    
    private void transformToText() throws Exception {
        logger.info("=== Transformando XML a texto plano ===");
        
        String textXSLT = """
            <?xml version="1.0" encoding="UTF-8"?>
            <xsl:stylesheet version="1.0" 
                            xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                            xmlns:p="http://example.com/persona">
                            
                <xsl:output method="text" encoding="UTF-8"/>
                
                <xsl:template match="/">
            =====================================
                    REPORTE DE PERSONAS
            =====================================
            
            Total de personas: <xsl:value-of select="count(//p:persona)"/>
            
            LISTADO:
            ========
            <xsl:for-each select="//p:persona">
                <xsl:sort select="p:apellidos" order="ascending"/>
            
            [<xsl:value-of select="position()"/>] <xsl:value-of select="p:nombre"/> <xsl:value-of select="p:apellidos"/>
                • Edad: <xsl:value-of select="p:edad"/> años
                • Email: <xsl:value-of select="p:email"/>
                • Categoría: <xsl:value-of select="p:categoria"/>
                • Ubicación: <xsl:value-of select="p:direccion/p:ciudad"/>, <xsl:value-of select="p:direccion/p:pais"/>
                • Estado: <xsl:choose><xsl:when test="p:activo='true'">ACTIVO</xsl:when><xsl:otherwise>INACTIVO</xsl:otherwise></xsl:choose>
            </xsl:for-each>
            
            RESUMEN POR CATEGORÍA:
            =====================
            • Empleados: <xsl:value-of select="count(//p:persona[p:categoria='empleado'])"/>
            • Estudiantes: <xsl:value-of select="count(//p:persona[p:categoria='estudiante'])"/>
            • Autónomos: <xsl:value-of select="count(//p:persona[p:categoria='autonomo'])"/>
            • Jubilados: <xsl:value-of select="count(//p:persona[p:categoria='jubilado'])"/>
            • Desempleados: <xsl:value-of select="count(//p:persona[p:categoria='desempleado'])"/>
            
            =====================================
                </xsl:template>
                
            </xsl:stylesheet>
            """;
        
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer(
            new StreamSource(new StringReader(textXSLT)));
        
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        StreamSource xmlSource = new StreamSource(xmlStream);
        
        StringWriter textWriter = new StringWriter();
        StreamResult textResult = new StreamResult(textWriter);
        
        transformer.transform(xmlSource, textResult);
        
        String textOutput = textWriter.toString();
        logger.info("Transformación a texto completada");
        logger.info("Texto generado:");
        
        String[] lines = textOutput.split("\n");
        for (String line : lines) {
            logger.info("{}", line);
        }
        
        xmlStream.close();
    }
    
    private void transformToSimplifiedXML() throws Exception {
        logger.info("=== Transformando XML a XML simplificado ===");
        
        String simplifyXSLT = """
            <?xml version="1.0" encoding="UTF-8"?>
            <xsl:stylesheet version="1.0" 
                            xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
                            xmlns:p="http://example.com/persona">
                            
                <xsl:output method="xml" encoding="UTF-8" indent="yes"/>
                
                <xsl:template match="/">
                    <directorio>
                        <metadatos>
                            <total><xsl:value-of select="count(//p:persona)"/></total>
                            <activos><xsl:value-of select="count(//p:persona[p:activo='true'])"/></activos>
                            <ciudades>
                                <xsl:value-of select="count(//p:direccion/p:ciudad)"/>
                            </ciudades>
                        </metadatos>
                        <contactos>
                            <xsl:for-each select="//p:persona[p:activo='true']">
                                <xsl:sort select="p:apellidos" order="ascending"/>
                                <contacto id="{@id}" categoria="{p:categoria}">
                                    <nombreCompleto><xsl:value-of select="p:nombre"/> <xsl:value-of select="p:apellidos"/></nombreCompleto>
                                    <email><xsl:value-of select="p:email"/></email>
                                    <ubicacion><xsl:value-of select="p:direccion/p:ciudad"/></ubicacion>
                                    <xsl:if test="p:telefono">
                                        <telefono><xsl:value-of select="p:telefono"/></telefono>
                                    </xsl:if>
                                </contacto>
                            </xsl:for-each>
                        </contactos>
                    </directorio>
                </xsl:template>
                
            </xsl:stylesheet>
            """;
        
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        // Configurar para evitar errores internos de Xalan
        try {
            transformerFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        } catch (Exception e) {
            // Ignorar si no soporta la característica
        }
        Transformer transformer = transformerFactory.newTransformer(
            new StreamSource(new StringReader(simplifyXSLT)));
        
        InputStream xmlStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        StreamSource xmlSource = new StreamSource(xmlStream);
        
        StringWriter xmlWriter = new StringWriter();
        StreamResult xmlResult = new StreamResult(xmlWriter);
        
        transformer.transform(xmlSource, xmlResult);
        
        String xmlOutput = xmlWriter.toString();
        logger.info("Transformación a XML simplificado completada");
        logger.info("XML simplificado generado:");
        
        String[] lines = xmlOutput.split("\n");
        for (String line : lines) {
            logger.info("  {}", line);
        }
        
        xmlStream.close();
    }
}