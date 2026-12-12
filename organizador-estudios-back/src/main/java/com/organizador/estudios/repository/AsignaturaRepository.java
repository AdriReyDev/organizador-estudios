// ===== 1 PAQUETE =====
// Carpeta donde vive este archivo
package com.organizador.estudios.repository;

// ===== 2 IMPORTACIONES =====
// Nuestra entidad: la tabla con la que trabajará el repositorio
import com.organizador.estudios.entity.Asignatura;
// Interface de Spring que ya trae el CRUD (findAll, findById, save, deleteById)
import org.springframework.data.jpa.repository.JpaRepository;

// ===== 3 REPOSITORIO =====
// Hereda el CRUD de Spring para la entidad Asignatura, cuyo id es Integer
public interface AsignaturaRepository extends JpaRepository <Asignatura, Integer>{
    // Vacío: Spring escribe el código y el SQL de cada método al arrancar
}
