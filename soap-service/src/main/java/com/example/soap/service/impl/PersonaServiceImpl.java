package com.example.soap.service.impl;

import com.example.soap.model.CategoriaType;
import com.example.soap.model.Persona;
import com.example.soap.repository.PersonaRepository;
import com.example.soap.service.PersonaService;
import com.example.soap.service.PersonaServiceException;
import com.example.soap.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jws.WebService;
import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio SOAP para gestión de personas
 */
@WebService(serviceName = "PersonaService", portName = "PersonaSoapPort", targetNamespace = "http://www.example.com/persona/service", endpointInterface = "com.example.soap.service.PersonaService")
public class PersonaServiceImpl implements PersonaService {

    private static final Logger logger = LoggerFactory.getLogger(PersonaServiceImpl.class);

    private final PersonaRepository personaRepository;
    private final ValidationUtils validationUtils;

    public PersonaServiceImpl() {
        this.personaRepository = new PersonaRepository();
        this.validationUtils = new ValidationUtils();
        logger.info("PersonaServiceImpl inicializado correctamente");
    }

    @Override
    public Persona getPersona(int personaId) throws PersonaServiceException {
        logger.info("=== DEBUG: Iniciando getPersona() ===");
        logger.info("DEBUG: personaId recibido = {}", personaId);
        logger.info("DEBUG: personaId.toString() = {}", Integer.toString(personaId));
        logger.info("DEBUG: personaId type = {}", "primitive int");
        logger.debug("Solicitando persona con ID: {}", personaId);

        if (personaId <= 0) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "El ID de la persona debe ser mayor que 0",
                    "ID proporcionado: " + personaId);
        }

        Optional<Persona> persona = personaRepository.findById(personaId);
        if (persona.isEmpty()) {
            logger.warn("Persona con ID {} no encontrada", personaId);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.PERSONA_NO_ENCONTRADA,
                    "Persona no encontrada",
                    "No existe una persona con ID: " + personaId);
        }

        logger.info("Persona encontrada: {} {}", persona.get().getNombre(), persona.get().getApellidos());
        return persona.get();
    }

    @Override
    public int createPersona(Persona persona) throws PersonaServiceException {
        if (persona == null) {
            logger.error("Error: el objeto persona recibido es NULL");
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "Los datos de la persona son obligatorios",
                    "El objeto persona no pudo ser deserializado");
        }
        logger.debug("Creando nueva persona: {} {}", persona.getNombre(), persona.getApellidos());

        // Validar datos de entrada
        validarPersona(persona, true);

        // Verificar que no existe una persona con el mismo email
        if (personaRepository.existsByEmail(persona.getEmail())) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.PERSONA_YA_EXISTE,
                    "Ya existe una persona con ese email",
                    "Email: " + persona.getEmail());
        }

        try {
            Persona nuevaPersona = personaRepository.create(persona);
            logger.info("Persona creada exitosamente con ID: {}", nuevaPersona.getId());
            return nuevaPersona.getId();
        } catch (Exception e) {
            logger.error("Error al crear persona", e);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_BASE_DATOS,
                    "Error interno al crear la persona",
                    e.getMessage());
        }
    }

    @Override
    public boolean updatePersona(Persona persona) throws PersonaServiceException {
        if (persona == null) {
            logger.error("Error: el objeto persona recibido es NULL");
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "Los datos de la persona son obligatorios",
                    "El objeto persona no pudo ser deserializado");
        }
        logger.debug("Actualizando persona con ID: {}", persona.getId());

        if (persona.getId() <= 0) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "El ID de la persona debe ser mayor que 0");
        }

        // Verificar que la persona existe
        if (personaRepository.findById(persona.getId()).isEmpty()) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.PERSONA_NO_ENCONTRADA,
                    "Persona no encontrada para actualización",
                    "No existe una persona con ID: " + persona.getId());
        }

        // Validar datos de entrada
        validarPersona(persona, false);

        try {
            boolean actualizada = personaRepository.update(persona);
            if (actualizada) {
                logger.info("Persona con ID {} actualizada exitosamente", persona.getId());
            }
            return actualizada;
        } catch (Exception e) {
            logger.error("Error al actualizar persona", e);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_BASE_DATOS,
                    "Error interno al actualizar la persona",
                    e.getMessage());
        }
    }

    @Override
    public boolean deletePersona(int personaId) throws PersonaServiceException {
        logger.debug("Eliminando persona con ID: {}", personaId);

        if (personaId <= 0) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "El ID de la persona debe ser mayor que 0");
        }

        // Verificar que la persona existe
        if (personaRepository.findById(personaId).isEmpty()) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.PERSONA_NO_ENCONTRADA,
                    "Persona no encontrada para eliminación",
                    "No existe una persona con ID: " + personaId);
        }

        try {
            boolean eliminada = personaRepository.deleteById(personaId);
            if (eliminada) {
                logger.info("Persona con ID {} eliminada exitosamente", personaId);
            }
            return eliminada;
        } catch (Exception e) {
            logger.error("Error al eliminar persona", e);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_BASE_DATOS,
                    "Error interno al eliminar la persona",
                    e.getMessage());
        }
    }

    @Override
    public List<Persona> getAllPersonas(int limite, int offset) throws PersonaServiceException {
        logger.debug("Obteniendo todas las personas con límite: {} y offset: {}", limite, offset);

        if (offset < 0) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "El offset no puede ser negativo");
        }

        if (limite < 0) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "El límite no puede ser negativo");
        }

        try {
            List<Persona> personas = (limite > 0 || offset > 0)
                    ? personaRepository.findAll(limite, offset)
                    : personaRepository.findAll();

            logger.info("Retornando {} personas", personas.size());
            return personas;
        } catch (Exception e) {
            logger.error("Error al obtener personas", e);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_BASE_DATOS,
                    "Error interno al obtener las personas",
                    e.getMessage());
        }
    }

    @Override
    public int getTotalPersonas() {
        int total = personaRepository.count();
        logger.debug("Total de personas: {}", total);
        return total;
    }

    @Override
    public List<Persona> getPersonasByCategoria(String categoria) throws PersonaServiceException {
        logger.debug("Buscando personas por categoría: {}", categoria);

        if (categoria == null || categoria.trim().isEmpty()) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "La categoría no puede estar vacía");
        }

        CategoriaType categoriaType;
        try {
            categoriaType = CategoriaType.fromValue(categoria.toLowerCase().trim());
        } catch (IllegalArgumentException e) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "Categoría no válida: " + categoria,
                    "Valores válidos: estudiante, empleado, jubilado, desempleado, autonomo");
        }

        try {
            List<Persona> personas = personaRepository.findByCategoria(categoriaType);
            logger.info("Encontradas {} personas de categoría {}", personas.size(), categoria);
            return personas;
        } catch (Exception e) {
            logger.error("Error al buscar personas por categoría", e);
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_BASE_DATOS,
                    "Error interno al buscar personas por categoría",
                    e.getMessage());
        }
    }

    /**
     * Valida los datos de una persona
     */
    private void validarPersona(Persona persona, boolean esNueva) throws PersonaServiceException {
        if (persona == null) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.DATOS_INVALIDOS,
                    "Los datos de la persona no pueden estar vacíos");
        }

        if (!validationUtils.isValidString(persona.getNombre())) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "El nombre es requerido y no puede estar vacío");
        }

        if (!validationUtils.isValidString(persona.getApellidos())) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "Los apellidos son requeridos y no pueden estar vacíos");
        }

        if (!validationUtils.isValidEmail(persona.getEmail())) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "El email no tiene un formato válido",
                    "Email: " + persona.getEmail());
        }

        if (persona.getEdad() < 0 || persona.getEdad() > 120) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "La edad debe estar entre 0 y 120 años",
                    "Edad: " + persona.getEdad());
        }

        if (persona.getTelefono() != null && !validationUtils.isValidPhoneNumber(persona.getTelefono())) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "El número de teléfono no tiene un formato válido",
                    "Teléfono: " + persona.getTelefono());
        }

        if (persona.getFechaNacimiento() == null) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "La fecha de nacimiento es requerida");
        }

        if (persona.getCategoria() == null) {
            throw new PersonaServiceException(
                    PersonaServiceException.Codigos.ERROR_VALIDACION,
                    "La categoría es requerida");
        }

        // Validar dirección si está presente
        if (persona.getDireccion() != null) {
            validationUtils.validarDireccion(persona.getDireccion());
        }
    }
}