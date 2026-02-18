package com.example.rest.repository;

import com.example.rest.model.CategoriaType;
import com.example.rest.model.Direccion;
import com.example.rest.model.Persona;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Repositorio en memoria para gestionar personas en el REST API
 * En un caso real, esto sería reemplazado por JPA/Hibernate con una base de datos
 */
@Repository
public class PersonaRepository {

    private static final Logger logger = LoggerFactory.getLogger(PersonaRepository.class);
    
    private final Map<Integer, Persona> personas;
    private final AtomicInteger idGenerator;

    public PersonaRepository() {
        this.personas = new ConcurrentHashMap<>();
        this.idGenerator = new AtomicInteger(1);
        
        // Inicializar con datos de ejemplo
        inicializarDatosEjemplo();
    }

    private void inicializarDatosEjemplo() {
        logger.info("Inicializando datos de ejemplo para REST API...");

        // Crear personas de ejemplo
        Persona juan = new Persona(1, "Juan", "García López", 30, "juan.garcia@example.com", 
                                 LocalDate.of(1994, 3, 15), CategoriaType.EMPLEADO);
        juan.setTelefono("+34 600 123 456");
        juan.setDireccion(new Direccion("Gran Vía", "123", "Madrid", "28013", "España"));

        Persona maria = new Persona(2, "María", "Rodríguez Martín", 22, "maria.rodriguez@universidad.edu", 
                                  LocalDate.of(2002, 7, 20), CategoriaType.ESTUDIANTE);
        maria.setTelefono("655 987 432");
        maria.setDireccion(new Direccion("Calle Mayor", "45", "Barcelona", "08001", "España"));

        Persona carlos = new Persona(3, "Carlos", "Sánchez Ruiz", 45, "carlos.sanchez@freelance.com", 
                                   LocalDate.of(1979, 11, 3), CategoriaType.AUTONOMO);
        carlos.setTelefono("+34 622 445 678");
        carlos.setDireccion(new Direccion("Avenida de la Paz", "89", "Valencia", "46001", "España"));

        Persona ana = new Persona(4, "Ana", "Morales Fernández", 68, "ana.morales@email.com", 
                                LocalDate.of(1956, 1, 15), CategoriaType.JUBILADO);
        ana.setDireccion(new Direccion("Plaza del Sol", "12", "Sevilla", "41001", "España"));

        Persona pedro = new Persona(5, "Pedro", "López Castro", 35, "pedro.lopez@gmail.com", 
                                  LocalDate.of(1989, 9, 12), CategoriaType.DESEMPLEADO);
        pedro.setTelefono("678 123 987");
        pedro.setDireccion(new Direccion("Calle de la Rosa", "67", "Bilbao", "48001", "España"));
        pedro.setActivo(false);

        // Agregar personas adicionales para mejor testing de paginación
        Persona lucia = new Persona(6, "Lucía", "Fernández Villa", 26, "lucia.fernandez@tech.com",
                                  LocalDate.of(1998, 2, 14), CategoriaType.EMPLEADO);
        lucia.setTelefono("+34 611 222 333");
        lucia.setDireccion(new Direccion("Calle Tecnología", "1", "Madrid", "28001", "España"));

        Persona miguel = new Persona(7, "Miguel", "Torres Ruiz", 19, "miguel.torres@uni.edu",
                                   LocalDate.of(2005, 8, 30), CategoriaType.ESTUDIANTE);
        miguel.setTelefono("644 555 666");
        miguel.setDireccion(new Direccion("Campus Universitario", "s/n", "Salamanca", "37008", "España"));

        // Agregar al repositorio
        personas.put(1, juan);
        personas.put(2, maria);
        personas.put(3, carlos);
        personas.put(4, ana);
        personas.put(5, pedro);
        personas.put(6, lucia);
        personas.put(7, miguel);

        idGenerator.set(8); // Próximo ID disponible

        logger.info("Inicializados {} registros de personas para REST API", personas.size());
    }

    /**
     * Crear una nueva persona
     */
    public Persona create(Persona persona) {
        logger.debug("Creando nueva persona: {}", persona.getNombre());
        
        int nuevoId = idGenerator.getAndIncrement();
        persona.setId(nuevoId);
        
        personas.put(nuevoId, persona);
        
        logger.info("Persona creada con ID: {}", nuevoId);
        return persona;
    }

    /**
     * Obtener persona por ID
     */
    public Optional<Persona> findById(Integer id) {
        logger.debug("Buscando persona con ID: {}", id);
        return Optional.ofNullable(personas.get(id));
    }

    /**
     * Obtener todas las personas
     */
    public List<Persona> findAll() {
        logger.debug("Obteniendo todas las personas");
        return new ArrayList<>(personas.values());
    }

    /**
     * Obtener personas con paginación
     */
    public List<Persona> findAll(int limite, int offset) {
        logger.debug("Obteniendo personas con límite: {} y offset: {}", limite, offset);
        
        List<Persona> todasPersonas = findAll();
        
        if (offset >= todasPersonas.size()) {
            return Collections.emptyList();
        }
        
        int fromIndex = offset;
        int toIndex = (limite > 0) ? Math.min(fromIndex + limite, todasPersonas.size()) : todasPersonas.size();
        
        return todasPersonas.subList(fromIndex, toIndex);
    }

    /**
     * Actualizar persona existente
     */
    public boolean update(Persona persona) {
        logger.debug("Actualizando persona con ID: {}", persona.getId());
        
        if (!personas.containsKey(persona.getId())) {
            logger.warn("Persona con ID {} no encontrada para actualización", persona.getId());
            return false;
        }
        
        personas.put(persona.getId(), persona);
        logger.info("Persona con ID {} actualizada correctamente", persona.getId());
        return true;
    }

    /**
     * Eliminar persona por ID
     */
    public boolean deleteById(Integer id) {
        logger.debug("Eliminando persona con ID: {}", id);
        
        Persona eliminada = personas.remove(id);
        if (eliminada != null) {
            logger.info("Persona con ID {} eliminada correctamente", id);
            return true;
        } else {
            logger.warn("Persona con ID {} no encontrada para eliminación", id);
            return false;
        }
    }

    /**
     * Verificar si existe una persona por email
     */
    public boolean existsByEmail(String email) {
        return personas.values().stream()
                .anyMatch(p -> p.getEmail().equalsIgnoreCase(email));
    }

    /**
     * Buscar personas por categoría
     */
    public List<Persona> findByCategoria(CategoriaType categoria) {
        logger.debug("Buscando personas por categoría: {}", categoria);
        
        return personas.values().stream()
                .filter(p -> p.getCategoria() == categoria)
                .collect(Collectors.toList());
    }

    /**
     * Obtener el número total de personas
     */
    public int count() {
        return personas.size();
    }

    /**
     * Contar personas por categoría
     */
    public Map<CategoriaType, Integer> countByCategoria() {
        logger.debug("Contando personas por categoría");
        
        return personas.values().stream()
                .collect(Collectors.groupingBy(
                    Persona::getCategoria,
                    Collectors.collectingAndThen(Collectors.toList(), List::size)
                ));
    }

    /**
     * Contar personas activas
     */
    public long countActivos() {
        return personas.values().stream()
                .filter(p -> p.isActivo() != null && p.isActivo())
                .count();
    }

    /**
     * Contar personas inactivas
     */
    public long countInactivos() {
        return personas.values().stream()
                .filter(p -> p.isActivo() == null || !p.isActivo())
                .count();
    }

    /**
     * Buscar personas por nombre (búsqueda parcial)
     */
    public List<Persona> findByNombreContaining(String nombre) {
        logger.debug("Buscando personas por nombre que contiene: {}", nombre);
        
        return personas.values().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()) ||
                           p.getApellidos().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Buscar personas por rango de edad
     */
    public List<Persona> findByEdadBetween(Integer edadMinima, Integer edadMaxima) {
        logger.debug("Buscando personas con edad entre {} y {}", edadMinima, edadMaxima);
        
        return personas.values().stream()
                .filter(p -> p.getEdad() != null && 
                           p.getEdad() >= edadMinima && 
                           p.getEdad() <= edadMaxima)
                .collect(Collectors.toList());
    }

    /**
     * Buscar personas por ciudad
     */
    public List<Persona> findByCiudad(String ciudad) {
        logger.debug("Buscando personas por ciudad: {}", ciudad);
        
        return personas.values().stream()
                .filter(p -> p.getDireccion() != null && 
                           p.getDireccion().getCiudad() != null &&
                           p.getDireccion().getCiudad().equalsIgnoreCase(ciudad))
                .collect(Collectors.toList());
    }

    /**
     * Limpiar el repositorio (para testing)
     */
    public void clear() {
        logger.warn("Limpiando repositorio de personas");
        personas.clear();
        idGenerator.set(1);
    }
}