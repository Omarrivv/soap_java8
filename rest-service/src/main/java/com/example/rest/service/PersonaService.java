package com.example.rest.service;

import com.example.rest.dto.*;

/**
 * Interfaz del servicio de negocio para personas
 */
public interface PersonaService {

    /**
     * Obtener todas las personas con paginación y filtros opcionales
     */
    PagedResponse<PersonaResponse> getAllPersonas(int page, int size, String categoria);

    /**
     * Obtener una persona por ID
     */
    PersonaResponse getPersonaById(Integer id);

    /**
     * Crear una nueva persona
     */
    PersonaResponse createPersona(CreatePersonaRequest createRequest);

    /**
     * Actualizar una persona existente
     */
    PersonaResponse updatePersona(UpdatePersonaRequest updateRequest);

    /**
     * Eliminar una persona por ID
     */
    boolean deletePersona(Integer id);

    /**
     * Obtener estadísticas generales
     */
    Object getStats();
}