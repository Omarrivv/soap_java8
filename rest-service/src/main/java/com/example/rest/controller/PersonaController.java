package com.example.rest.controller;

import com.example.rest.dto.*;
import com.example.rest.service.PersonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import java.util.List;

/**
 * Controlador REST para la gestión de personas
 */
@RestController
@RequestMapping("/api/v1/personas")
@Validated
@Tag(name = "Personas", description = "API para gestión de personas")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:8080"})
public class PersonaController {

    private static final Logger logger = LoggerFactory.getLogger(PersonaController.class);

    private final PersonaService personaService;

    @Autowired
    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    /**
     * Obtener todas las personas
     */
    @Operation(summary = "Obtener todas las personas",
               description = "Retorna una lista paginada de todas las personas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de personas obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))),
        @ApiResponse(responseCode = "400", description = "Parámetros de paginación inválidos"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<com.example.rest.dto.ApiResponse<PagedResponse<PersonaResponse>>> getAllPersonas(
            @Parameter(description = "Número de página (base 0)", example = "0")
            @RequestParam(defaultValue = "0") @Min(0) int page,
            
            @Parameter(description = "Tamaño de página", example = "10")
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            
            @Parameter(description = "Filtro por categoría")
            @RequestParam(required = false) String categoria,
            
            HttpServletRequest request) {

        logger.info("GET /api/v1/personas - page: {}, size: {}, categoria: {}", page, size, categoria);

        try {
            PagedResponse<PersonaResponse> personas = personaService.getAllPersonas(page, size, categoria);
            
            com.example.rest.dto.ApiResponse<PagedResponse<PersonaResponse>> response = 
                com.example.rest.dto.ApiResponse.success("Personas obtenidas exitosamente", personas);
            response.setPath(request.getRequestURI());
            
            logger.info("Retornando {} personas", personas.getContent().size());
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Error al obtener personas", e);
            com.example.rest.dto.ApiResponse<PagedResponse<PersonaResponse>> errorResponse =
                com.example.rest.dto.ApiResponse.error("Error al obtener las personas");
            errorResponse.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    /**
     * Obtener una persona por ID
     */
    @Operation(summary = "Obtener una persona por ID",
               description = "Retorna una persona específica por su ID único")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Persona encontrada",
                    content = @Content(schema = @Schema(implementation = PersonaResponse.class))),
        @ApiResponse(responseCode = "404", description = "Persona no encontrada"),
        @ApiResponse(responseCode = "400", description = "ID inválido"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<com.example.rest.dto.ApiResponse<PersonaResponse>> getPersonaById(
            @Parameter(description = "ID de la persona", example = "1")
            @PathVariable @Min(1) Integer id,
            HttpServletRequest request) {

        logger.info("GET /api/v1/personas/{}", id);

        try {
            PersonaResponse persona = personaService.getPersonaById(id);
            
            if (persona == null) {
                com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                    com.example.rest.dto.ApiResponse.error("Persona no encontrada");
                response.setPath(request.getRequestURI());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.success("Persona encontrada", persona);
            response.setPath(request.getRequestURI());

            logger.info("Persona encontrada: {} {}", persona.getNombre(), persona.getApellidos());
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            logger.warn("ID inválido: {}", id, e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("ID inválido: " + e.getMessage());
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            
        } catch (Exception e) {
            logger.error("Error al obtener persona con ID: " + id, e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("Error interno del servidor");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Crear una nueva persona
     */
    @Operation(summary = "Crear una nueva persona",
               description = "Crea una nueva persona en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Persona creada exitosamente",
                    content = @Content(schema = @Schema(implementation = PersonaResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "409", description = "Email ya existe"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<com.example.rest.dto.ApiResponse<PersonaResponse>> createPersona(
            @Valid @RequestBody CreatePersonaRequest createRequest,
            HttpServletRequest request) {

        logger.info("POST /api/v1/personas - creando persona: {} {}", 
                   createRequest.getNombre(), createRequest.getApellidos());

        try {
            PersonaResponse nuevaPersona = personaService.createPersona(createRequest);
            
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.success("Persona creada exitosamente", nuevaPersona);
            response.setPath(request.getRequestURI());

            logger.info("Persona creada con ID: {}", nuevaPersona.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (IllegalArgumentException e) {
            logger.warn("Datos inválidos al crear persona", e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("Datos inválidos: " + e.getMessage());
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (IllegalStateException e) {
            logger.warn("Email ya existe", e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("El email ya está registrado");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

        } catch (Exception e) {
            logger.error("Error al crear persona", e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("Error interno del servidor");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Actualizar una persona existente
     */
    @Operation(summary = "Actualizar una persona", 
               description = "Actualiza los datos de una persona existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Persona actualizada exitosamente",
                    content = @Content(schema = @Schema(implementation = PersonaResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Persona no encontrada"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<com.example.rest.dto.ApiResponse<PersonaResponse>> updatePersona(
            @Parameter(description = "ID de la persona a actualizar")
            @PathVariable @Min(1) Integer id,
            @Valid @RequestBody UpdatePersonaRequest updateRequest,
            HttpServletRequest request) {

        logger.info("PUT /api/v1/personas/{} - actualizando persona", id);

        // Validar que el ID del path coincida con el del body
        if (!id.equals(updateRequest.getId())) {
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("El ID del path no coincide con el ID del cuerpo de la petición");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            PersonaResponse personaActualizada = personaService.updatePersona(updateRequest);
            
            if (personaActualizada == null) {
                com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                    com.example.rest.dto.ApiResponse.error("Persona no encontrada");
                response.setPath(request.getRequestURI());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.success("Persona actualizada exitosamente", personaActualizada);
            response.setPath(request.getRequestURI());

            logger.info("Persona actualizada: ID {}", id);
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            logger.warn("Datos inválidos al actualizar persona", e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("Datos inválidos: " + e.getMessage());
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception e) {
            logger.error("Error al actualizar persona con ID: " + id, e);
            com.example.rest.dto.ApiResponse<PersonaResponse> response = 
                com.example.rest.dto.ApiResponse.error("Error interno del servidor");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Eliminar una persona
     */
    @Operation(summary = "Eliminar una persona",
               description = "Elimina una persona del sistema por su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Persona eliminada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Persona no encontrada"),
        @ApiResponse(responseCode = "400", description = "ID inválido"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<com.example.rest.dto.ApiResponse<Void>> deletePersona(
            @Parameter(description = "ID de la persona a eliminar")
            @PathVariable @Min(1) Integer id,
            HttpServletRequest request) {

        logger.info("DELETE /api/v1/personas/{}", id);

        try {
            boolean eliminada = personaService.deletePersona(id);
            
            if (!eliminada) {
                com.example.rest.dto.ApiResponse<Void> response = 
                    com.example.rest.dto.ApiResponse.error("Persona no encontrada");
                response.setPath(request.getRequestURI());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            com.example.rest.dto.ApiResponse<Void> response = 
                com.example.rest.dto.ApiResponse.success("Persona eliminada exitosamente");
            response.setPath(request.getRequestURI());

            logger.info("Persona eliminada: ID {}", id);
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            logger.warn("ID inválido al eliminar persona", e);
            com.example.rest.dto.ApiResponse<Void> response = 
                com.example.rest.dto.ApiResponse.error("ID inválido: " + e.getMessage());
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        } catch (Exception e) {
            logger.error("Error al eliminar persona con ID: " + id, e);
            com.example.rest.dto.ApiResponse<Void> response = 
                com.example.rest.dto.ApiResponse.error("Error interno del servidor");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * Obtener estadísticas de personas
     */
    @Operation(summary = "Obtener estadísticas",
               description = "Retorna estadísticas generales sobre las personas")
    @GetMapping("/stats")
    public ResponseEntity<com.example.rest.dto.ApiResponse<Object>> getStats(HttpServletRequest request) {
        logger.info("GET /api/v1/personas/stats");

        try {
            Object stats = personaService.getStats();
            
            com.example.rest.dto.ApiResponse<Object> response = 
                com.example.rest.dto.ApiResponse.success("Estadísticas obtenidas exitosamente", stats);
            response.setPath(request.getRequestURI());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error al obtener estadísticas", e);
            com.example.rest.dto.ApiResponse<Object> response = 
                com.example.rest.dto.ApiResponse.error("Error al obtener estadísticas");
            response.setPath(request.getRequestURI());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}