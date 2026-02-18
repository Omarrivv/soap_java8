package com.example.rest.service.impl;

import com.example.rest.dto.*;
import com.example.rest.model.CategoriaType;
import com.example.rest.model.Direccion;
import com.example.rest.model.Persona;
import com.example.rest.repository.PersonaRepository;
import com.example.rest.service.PersonaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de negocio para personas
 */
@Service
public class PersonaServiceImpl implements PersonaService {

    private static final Logger logger = LoggerFactory.getLogger(PersonaServiceImpl.class);

    private final PersonaRepository personaRepository;

    @Autowired
    public PersonaServiceImpl(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Override
    public PagedResponse<PersonaResponse> getAllPersonas(int page, int size, String categoria) {
        logger.debug("Obteniendo personas: page={}, size={}, categoria={}", page, size, categoria);

        List<Persona> todasPersonas;
        
        if (categoria != null && !categoria.trim().isEmpty()) {
            try {
                CategoriaType categoriaType = CategoriaType.fromValue(categoria.toLowerCase().trim());
                todasPersonas = personaRepository.findByCategoria(categoriaType);
            } catch (IllegalArgumentException e) {
                logger.warn("Categoría inválida: {}", categoria);
                throw new IllegalArgumentException("Categoría no válida: " + categoria);
            }
        } else {
            todasPersonas = personaRepository.findAll();
        }

        // Calcular paginación
        int totalElements = todasPersonas.size();
        int startIndex = page * size;
        int endIndex = Math.min(startIndex + size, totalElements);

        List<Persona> personasPagina;
        if (startIndex >= totalElements) {
            personasPagina = Collections.emptyList();
        } else {
            personasPagina = todasPersonas.subList(startIndex, endIndex);
        }

        // Convertir a DTOs
        List<PersonaResponse> personaResponses = personasPagina.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        logger.info("Retornando {} personas de un total de {} (página {}, tamaño {})", 
                   personaResponses.size(), totalElements, page, size);

        return new PagedResponse<>(personaResponses, page, size, totalElements);
    }

    @Override
    public PersonaResponse getPersonaById(Integer id) {
        logger.debug("Buscando persona con ID: {}", id);

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }

        Optional<Persona> persona = personaRepository.findById(id);
        if (persona.isEmpty()) {
            logger.warn("Persona no encontrada con ID: {}", id);
            return null;
        }

        PersonaResponse response = convertToResponse(persona.get());
        logger.info("Persona encontrada: {} {}", response.getNombre(), response.getApellidos());
        return response;
    }

    @Override
    public PersonaResponse createPersona(CreatePersonaRequest createRequest) {
        logger.debug("Creando persona: {} {}", createRequest.getNombre(), createRequest.getApellidos());

        // Validar que no existe email duplicado
        if (personaRepository.existsByEmail(createRequest.getEmail())) {
            logger.warn("Intento de crear persona con email duplicado: {}", createRequest.getEmail());
            throw new IllegalStateException("Ya existe una persona con el email: " + createRequest.getEmail());
        }

        // Convertir a modelo de dominio
        Persona persona = convertToEntity(createRequest);
        
        // Guardar
        Persona personaGuardada = personaRepository.create(persona);
        
        PersonaResponse response = convertToResponse(personaGuardada);
        logger.info("Persona creada exitosamente con ID: {}", response.getId());
        return response;
    }

    @Override
    public PersonaResponse updatePersona(UpdatePersonaRequest updateRequest) {
        logger.debug("Actualizando persona con ID: {}", updateRequest.getId());

        if (updateRequest.getId() == null || updateRequest.getId() <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }

        // Verificar que la persona existe
        Optional<Persona> personaExistente = personaRepository.findById(updateRequest.getId());
        if (personaExistente.isEmpty()) {
            logger.warn("Persona no encontrada para actualización con ID: {}", updateRequest.getId());
            return null;
        }

        // Verificar email duplicado (solo si cambió)
        if (!personaExistente.get().getEmail().equalsIgnoreCase(updateRequest.getEmail()) &&
            personaRepository.existsByEmail(updateRequest.getEmail())) {
            throw new IllegalStateException("Ya existe una persona con el email: " + updateRequest.getEmail());
        }

        // Convertir y actualizar
        Persona persona = convertToEntity(updateRequest);
        
        boolean actualizada = personaRepository.update(persona);
        if (!actualizada) {
            logger.error("Error al actualizar persona con ID: {}", updateRequest.getId());
            throw new RuntimeException("Error al actualizar la persona");
        }

        PersonaResponse response = convertToResponse(persona);
        logger.info("Persona actualizada exitosamente: ID {}", response.getId());
        return response;
    }

    @Override
    public boolean deletePersona(Integer id) {
        logger.debug("Eliminando persona con ID: {}", id);

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un número positivo");
        }

        boolean eliminada = personaRepository.deleteById(id);
        if (eliminada) {
            logger.info("Persona eliminada exitosamente: ID {}", id);
        } else {
            logger.warn("Persona no encontrada para eliminación: ID {}", id);
        }
        return eliminada;
    }

    @Override
    public Object getStats() {
        logger.debug("Obteniendo estadísticas de personas");

        int total = personaRepository.count();
        Map<CategoriaType, Integer> porCategoria = personaRepository.countByCategoria();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("porCategoria", porCategoria);
        stats.put("activos", personaRepository.countActivos());
        stats.put("inactivos", personaRepository.countInactivos());

        logger.info("Estadísticas calculadas: total={}", total);
        return stats;
    }

    // Métodos de conversión
    
    private PersonaResponse convertToResponse(Persona persona) {
        PersonaResponse response = new PersonaResponse();
        response.setId(persona.getId());
        response.setNombre(persona.getNombre());
        response.setApellidos(persona.getApellidos());
        response.setEdad(persona.getEdad());
        response.setEmail(persona.getEmail());
        response.setTelefono(persona.getTelefono());
        response.setFechaNacimiento(persona.getFechaNacimiento());
        response.setCategoria(persona.getCategoria().getValue());
        response.setActivo(persona.isActivo());

        if (persona.getDireccion() != null) {
            response.setDireccion(convertDireccionToDto(persona.getDireccion()));
        }

        return response;
    }

    private Persona convertToEntity(CreatePersonaRequest request) {
        Persona persona = new Persona();
        persona.setNombre(request.getNombre().trim());
        persona.setApellidos(request.getApellidos().trim());
        persona.setEdad(request.getEdad());
        persona.setEmail(request.getEmail().toLowerCase().trim());
        persona.setTelefono(request.getTelefono() != null ? request.getTelefono().trim() : null);
        persona.setFechaNacimiento(request.getFechaNacimiento());
        persona.setCategoria(CategoriaType.fromValue(request.getCategoria().toLowerCase().trim()));
        persona.setActivo(request.getActivo() != null ? request.getActivo() : true);

        if (request.getDireccion() != null) {
            persona.setDireccion(convertDireccionToEntity(request.getDireccion()));
        }

        return persona;
    }

    private Persona convertToEntity(UpdatePersonaRequest request) {
        Persona persona = new Persona();
        persona.setId(request.getId());
        persona.setNombre(request.getNombre().trim());
        persona.setApellidos(request.getApellidos().trim());
        persona.setEdad(request.getEdad());
        persona.setEmail(request.getEmail().toLowerCase().trim());
        persona.setTelefono(request.getTelefono() != null ? request.getTelefono().trim() : null);
        persona.setFechaNacimiento(request.getFechaNacimiento());
        persona.setCategoria(CategoriaType.fromValue(request.getCategoria().toLowerCase().trim()));
        persona.setActivo(request.getActivo() != null ? request.getActivo() : true);

        if (request.getDireccion() != null) {
            persona.setDireccion(convertDireccionToEntity(request.getDireccion()));
        }

        return persona;
    }

    private DireccionDto convertDireccionToDto(Direccion direccion) {
        return new DireccionDto(
            direccion.getCalle(),
            direccion.getNumero(),
            direccion.getCiudad(),
            direccion.getCodigoPostal(),
            direccion.getPais()
        );
    }

    private Direccion convertDireccionToEntity(DireccionDto direccionDto) {
        return new Direccion(
            direccionDto.getCalle().trim(),
            direccionDto.getNumero().trim(),
            direccionDto.getCiudad().trim(),
            direccionDto.getCodigoPostal() != null ? direccionDto.getCodigoPostal().trim() : null,
            direccionDto.getPais() != null ? direccionDto.getPais().trim() : "España"
        );
    }
}