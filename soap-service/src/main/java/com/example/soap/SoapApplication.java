package com.example.soap;

import com.example.soap.service.impl.PersonaServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.ws.Endpoint;

/**
 * Aplicación principal para ejecutar el servidor SOAP
 */
public class SoapApplication {

    private static final Logger logger = LoggerFactory.getLogger(SoapApplication.class);
    
    private static final String SERVICE_URL = "http://localhost:8080/soap/PersonaService";
    
    public static void main(String[] args) {
        try {
            logger.info("=== Iniciando Servidor SOAP ===");
            logger.info("URL del servicio: {}", SERVICE_URL);
            
            // Crear e implementar el servicio
            PersonaServiceImpl personaService = new PersonaServiceImpl();
            
            // Publicar el servicio SOAP
            Endpoint endpoint = Endpoint.publish(SERVICE_URL, personaService);
            
            if (endpoint.isPublished()) {
                logger.info("✅ Servicio SOAP publicado exitosamente");
                logger.info("📄 WSDL disponible en: {}?wsdl", SERVICE_URL);
                logger.info("🔧 Para probar el servicio, usa herramientas como SoapUI o Postman");
                logger.info("⚡ Operaciones disponibles:");
                logger.info("   - GetPersona: Obtener persona por ID");
                logger.info("   - CreatePersona: Crear nueva persona");
                logger.info("   - UpdatePersona: Actualizar persona existente");
                logger.info("   - DeletePersona: Eliminar persona");
                logger.info("   - GetAllPersonas: Obtener todas las personas");
                logger.info("   - GetTotalPersonas: Contar personas");
                logger.info("   - GetPersonasByCategoria: Buscar por categoría");
                
                logger.info("💡 Ejemplo de llamada SOAP:");
                printSoapExample();
                
                logger.info("🛑 Presiona Ctrl+C para detener el servidor");
                
                // Mantener el servidor ejecutándose
                synchronized (SoapApplication.class) {
                    try {
                        SoapApplication.class.wait();
                    } catch (InterruptedException e) {
                        logger.info("Servidor interrumpido, cerrando...");
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                logger.error("❌ Error: No se pudo publicar el servicio SOAP");
                System.exit(1);
            }
            
        } catch (Exception e) {
            logger.error("❌ Error fatal al iniciar el servidor SOAP", e);
            System.exit(1);
        } finally {
            logger.info("=== Servidor SOAP finalizado ===");
        }
    }
    
    private static void printSoapExample() {
        logger.info("");
        logger.info("📋 Ejemplo de mensaje SOAP (GetPersona):");
        logger.info("POST {}?wsdl", SERVICE_URL);
        logger.info("Content-Type: text/xml; charset=utf-8");
        logger.info("SOAPAction: \"http://www.example.com/persona/service/GetPersona\"");
        logger.info("");
        logger.info("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        logger.info("<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\"");
        logger.info("               xmlns:ser=\"http://www.example.com/persona/service\">");
        logger.info("  <soap:Header/>");
        logger.info("  <soap:Body>");
        logger.info("    <ser:GetPersona>");
        logger.info("      <ser:personaId>1</ser:personaId>");
        logger.info("    </ser:GetPersona>");
        logger.info("  </soap:Body>");
        logger.info("</soap:Envelope>");
        logger.info("");
        
        logger.info("📋 Ejemplo usando curl:");
        logger.info("curl -X POST \\");
        logger.info("  -H 'Content-Type: text/xml; charset=utf-8' \\");
        logger.info("  -H 'SOAPAction: \"http://www.example.com/persona/service/GetPersona\"' \\");
        logger.info("  -d @soap-request.xml \\");
        logger.info("  {}", SERVICE_URL);
        logger.info("");
    }
}