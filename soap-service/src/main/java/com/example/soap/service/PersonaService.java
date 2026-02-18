package com.example.soap.service;

import com.example.soap.model.Persona;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import java.util.List;

/**
 * Interfaz del servicio SOAP para gestión de personas
 */
@WebService(name = "PersonaPortType", targetNamespace = "http://www.example.com/persona/service")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public interface PersonaService {

    /**
     * Obtener una persona por su ID
     *
     * @param personaId ID de la persona
     * @return Persona encontrada
     * @throws PersonaServiceException si la persona no existe
     */
    @WebMethod(operationName = "GetPersona")
    @WebResult(name = "persona")
    Persona getPersona(@WebParam(name = "personaId") int personaId) throws PersonaServiceException;

    /**
     * Crear una nueva persona
     *
     * @param persona Datos de la persona a crear
     * @return ID de la persona creada
     * @throws PersonaServiceException si hay error en la creación
     */
    @WebMethod(operationName = "CreatePersona")
    @WebResult(name = "personaId")
    int createPersona(@WebParam(name = "persona") Persona persona) throws PersonaServiceException;

    /**
     * Actualizar una persona existente
     *
     * @param persona Datos actualizados de la persona
     * @return true si se actualizó correctamente
     * @throws PersonaServiceException si la persona no existe o hay error
     */
    @WebMethod(operationName = "UpdatePersona")
    @WebResult(name = "exito")
    boolean updatePersona(@WebParam(name = "persona") Persona persona) throws PersonaServiceException;

    /**
     * Eliminar una persona por su ID
     *
     * @param personaId ID de la persona a eliminar
     * @return true si se eliminó correctamente
     * @throws PersonaServiceException si la persona no existe
     */
    @WebMethod(operationName = "DeletePersona")
    @WebResult(name = "exito")
    boolean deletePersona(@WebParam(name = "personaId") int personaId) throws PersonaServiceException;

    /**
     * Obtener todas las personas con paginación opcional
     *
     * @param limite  Número máximo de resultados (0 = sin límite)
     * @param offset  Número de registros a omitir
     * @return Lista de personas
     * @throws PersonaServiceException si hay error en la consulta
     */
    @WebMethod(operationName = "GetAllPersonas")
    @WebResult(name = "personas")
    List<Persona> getAllPersonas(
        @WebParam(name = "limite") int limite,
        @WebParam(name = "offset") int offset
    ) throws PersonaServiceException;

    /**
     * Obtener el número total de personas
     *
     * @return Número total de personas
     */
    @WebMethod(operationName = "GetTotalPersonas")
    @WebResult(name = "total")
    int getTotalPersonas();

    /**
     * Buscar personas por categoría
     *
     * @param categoria Categoría a buscar
     * @return Lista de personas de esa categoría
     * @throws PersonaServiceException si hay error en la búsqueda
     */
    @WebMethod(operationName = "GetPersonasByCategoria")
    @WebResult(name = "personas")
    List<Persona> getPersonasByCategoria(@WebParam(name = "categoria") String categoria)
        throws PersonaServiceException;
}