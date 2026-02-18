package com.example.xml.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.xml.generated.*;
import javax.xml.bind.*;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.io.StringWriter;
import java.util.GregorianCalendar;

/**
 * Procesador XML usando JAXB (Java Architecture for XML Binding)
 * 
 * JAXB permite el binding automático entre objetos Java y XML.
 * Ventajas: Muy fácil de usar, type-safe, automático
 * Desventajas: Requiere clases anotadas, menos control sobre el formato
 */
public class JAXBProcessor {
    
    private static final Logger logger = LoggerFactory.getLogger(JAXBProcessor.class);
    
    public void processXML() throws Exception {
        logger.info("Procesando XML con JAXB...");
        
        // 1. Unmarshalling: XML -> Objetos Java
        PersonasType personas = unmarshalFromXML();
        
        // 2. Procesar objetos Java
        processPersonasObject(personas);
        
        // 3. Modificar datos
        modifyPersonasObject(personas);
        
        // 4. Marshalling: Objetos Java -> XML
        marshalToXML(personas);
        
        logger.info("Procesamiento JAXB completado");
    }
    
    private PersonasType unmarshalFromXML() throws Exception {
        logger.info("=== Unmarshalling XML a objetos Java ===");
        
        JAXBContext context = JAXBContext.newInstance(PersonasType.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        
        // Leer desde classpath
        java.io.InputStream inputStream = getClass().getClassLoader().getResourceAsStream("xml/personas.xml");
        PersonasType personas = (PersonasType) unmarshaller.unmarshal(inputStream);
        
        logger.info("XML unmarshalling completado. Personas cargadas: {}", 
                   personas.getPersona().size());
        
        return personas;
    }
    
    private void processPersonasObject(PersonasType personas) {
        logger.info("=== Procesando objetos Java ===");
        
        logger.info("Total de personas: {}", personas.getTotal());
        
        for (PersonaType persona : personas.getPersona()) {
            logger.info("Persona {}: {} {} ({} años)",
                       persona.getId(), 
                       persona.getNombre(),
                       persona.getApellidos(),
                       persona.getEdad());
            
            logger.info("  Email: {}, Categoría: {}, Activo: {}",
                       persona.getEmail(),
                       persona.getCategoria(),
                       persona.isActivo());
            
            if (persona.getDireccion() != null) {
                DireccionType dir = persona.getDireccion();
                logger.info("  Dirección: {} {} - {} {} ({})",
                           dir.getCalle(), dir.getNumero(),
                           dir.getCodigoPostal(), dir.getCiudad(), dir.getPais());
            }
            
            if (persona.getFechaNacimiento() != null) {
                logger.info("  Fecha nacimiento: {}", persona.getFechaNacimiento().toString());
            }
        }
        
        // Estadísticas
        long empleados = personas.getPersona().stream()
                .filter(p -> CategoriaType.EMPLEADO.equals(p.getCategoria()))
                .count();
        long estudiantes = personas.getPersona().stream()
                .filter(p -> CategoriaType.ESTUDIANTE.equals(p.getCategoria()))
                .count();
        long activos = personas.getPersona().stream()
                .filter(PersonaType::isActivo)
                .count();
        
        logger.info("Estadísticas: {} empleados, {} estudiantes, {} activos",
                   empleados, estudiantes, activos);
    }
    
    private void modifyPersonasObject(PersonasType personas) throws Exception {
        logger.info("=== Modificando objetos Java ===");
        
        // Agregar nueva persona
        PersonaType nuevaPersona = new PersonaType();
        nuevaPersona.setId(personas.getPersona().size() + 1);
        nuevaPersona.setNombre("Isabella");
        nuevaPersona.setApellidos("Torres Jiménez");
        nuevaPersona.setEdad(26);
        nuevaPersona.setEmail("isabella.torres@example.com");
        nuevaPersona.setTelefono("+34 688 999 000");
        nuevaPersona.setCategoria(CategoriaType.EMPLEADO);
        nuevaPersona.setActivo(true);
        
        // Fecha de nacimiento
        GregorianCalendar calendar = new GregorianCalendar(1997, 7, 25); // Mes 0-based
        XMLGregorianCalendar xmlDate = DatatypeFactory.newInstance().newXMLGregorianCalendar(calendar);
        nuevaPersona.setFechaNacimiento(xmlDate);
        
        // Dirección
        DireccionType direccion = new DireccionType();
        direccion.setCalle("Calle de Alcalá");
        direccion.setNumero("300");
        direccion.setCiudad("Madrid");
        direccion.setCodigoPostal("28027");
        direccion.setPais(PaisType.ESPAÑA);
        nuevaPersona.setDireccion(direccion);
        
        personas.getPersona().add(nuevaPersona);
        personas.setTotal(personas.getPersona().size());
        
        logger.info("Nueva persona agregada. Total actualizado: {}", personas.getTotal());
        
        // Modificar persona existente
        if (!personas.getPersona().isEmpty()) {
            PersonaType primera = personas.getPersona().get(0);
            logger.info("Modificando edad de {} de {} a {}", 
                       primera.getNombre(), primera.getEdad(), primera.getEdad() + 1);
            primera.setEdad(primera.getEdad() + 1);
        }
    }
    
    private void marshalToXML(PersonasType personas) throws Exception {
        logger.info("=== Marshalling objetos Java a XML ===");
        
        JAXBContext context = JAXBContext.newInstance(PersonasType.class);
        Marshaller marshaller = context.createMarshaller();
        
        // Configurar formato
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
        
        StringWriter writer = new StringWriter();
        marshaller.marshal(personas, writer);
        
        String xmlResult = writer.toString();
        logger.info("XML generado con JAXB:");
        
        // Mostrar primeras líneas
        String[] lines = xmlResult.split("\n");
        for (int i = 0; i < Math.min(15, lines.length); i++) {
            logger.info("  {}", lines[i]);
        }
        if (lines.length > 15) {
            logger.info("  ... ({} líneas más)", lines.length - 15);
        }
    }
}