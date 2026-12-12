// ===== 1 PAQUETE =====
// Carpeta donde vive este archivo
package com.organizador.estudios.service;

// ===== 2 IMPORTACIONES =====
// La entidad que maneja este servicio
import com.organizador.estudios.entity.Asignatura;
// El repositorio para acceder a la tabla
import com.organizador.estudios.repository.AsignaturaRepository;
// @Service: marca la clase como servicio de Spring
import org.springframework.stereotype.Service;
// List: lista de objetos · Optional: caja que puede venir llena o vacía
import java.util.List;
import java.util.Optional;

// ===== 3 SERVICIO =====
// Spring crea un único objeto de esta clase y lo inyecta donde se pida
@Service
public class AsignaturaService {

    // Repositorio que usaremos; final = no cambia una vez asignado
    private final AsignaturaRepository asignaturaRepository;

    // Constructor: Spring nos pasa el repositorio (inyección de dependencias)
    public AsignaturaService(AsignaturaRepository asignaturaRepository) {
        // Guardamos el repositorio recibido en el atributo
        this.asignaturaRepository = asignaturaRepository;
    }

    // Devuelve todas las asignaturas(SELECT + FROM asignatura)
    public List<Asignatura> listar() {
        // findAll viene heredado de JpaRepository
        return asignaturaRepository.findAll();
    }

    // Buscar una asignatura por id; Opcional vacío si no existe
    public Optional<Asignatura> buscarPorId(Integer id) {
        // findById ya devuelve un Optional
        return asignaturaRepository.findById(id);
    }

    // Crea una asignatura nueva (Insert)
    public Asignatura crear(Asignatura asignatura) {
        // Id a null para que MySQL genere uno nuevo y nunca se pise otra fila
        asignatura.setId(null);
        // save sin id = INSERT; devuelve la asignatura ya con su id
        return asignaturaRepository.save(asignatura);
    }

    // Modifica una existente (UPDATE); Optional vacío si no existe
    public Optional<Asignatura> actualizar(Integer id, Asignatura datos) {
        if (!asignaturaRepository.existsById(id)) {
            // Si no existe ese id, devolvemos la caja vacía
            return Optional.empty();
        }
        // Si existe, forzamos el id de la URL y save hace UPDATE
        datos.setId(id);
        return Optional.of(asignaturaRepository.save(datos));
    }

    // Borra por id (DELETE); true si se borró, false si no existía
    public boolean eliminar(Integer id) {
        // Si no existe, avisamos con false
        if (!asignaturaRepository.existsById(id)) {
            return false;
        }
        // Borra la fila
        asignaturaRepository.deleteById(id);
        // Avisamos de que se borró
        return true;
    }
}