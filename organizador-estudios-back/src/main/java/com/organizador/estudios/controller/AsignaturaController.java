package com.organizador.estudios.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organizador.estudios.entity.Asignatura;
import com.organizador.estudios.service.AsignaturaService;

// ===== 3 CONTROLADOR =====
// Clase que recibe peticiones HTTP y responde en JSON
@RestController
// Todas sus URLs empiezan por /api/asignaturas
@RequestMapping("/api/asignaturas")
// Deja pasar a Angular. El backend da permiso al navegador
@CrossOrigin(origins = "http://localhost:4200")
public class AsignaturaController {
    // Servicio que hace el trabajo; final = no cambia
    private final AsignaturaService asignaturaService;

    // Spring nos pasa el servicio ( inyección por constructor)
    public AsignaturaController(AsignaturaService asignaturaService) {
        this.asignaturaService = asignaturaService;
    }

    // GET /api/asignaturas -> lista de todas
    @GetMapping
    public List<Asignatura> listar() {
        // Spring convierte la lista a JSON y responde 200
        return asignaturaService.listar();
    }

    // GET /api/asignaturas/3 -> la asignatura 3; @PathVariable saca el 3 de la URL
    @GetMapping("/{id}")
    public ResponseEntity<Asignatura> buscarPorId(@PathVariable Integer id) {
        // Pedimos la caja al servicio
        Optional<Asignatura> asignatura = asignaturaService.buscarPorId(id);
        // Si la caja está vacía respondemos 404 Not Found
        if (asignatura.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        // Si está llena respondemos 200 ok conm la asginatura
        return ResponseEntity.ok(asignatura.get());
    }

    // POST /api/asignaturas -> crea; @RequestBody convierte el JSON en objeto
    @PostMapping
    public ResponseEntity<Asignatura> crear(@RequestBody Asignatura asignatura) {
        Asignatura nueva = asignaturaService.crear(asignatura);
        // 201 Created = se ha creado algo nuevo
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    // PUT /api/asignaturas/3 -> modifica la 3 con los datos del JSON
    @PutMapping("/{id}")
    public ResponseEntity<Asignatura> actualizar(@PathVariable Integer id, @RequestBody Asignatura datos) {
        // Pedimos la caja al servicio
        Optional<Asignatura> cambiada = asignaturaService.actualizar(id, datos);
        // Caja vacía no existe ese id -> 404
        if (cambiada.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        // Caja llena: 200 con la asignatura modificada
        return ResponseEntity.ok(cambiada.get());
    }

    // DELETE /api/asignaturas/3 -> borra la 3
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        // false: no existía -> 404
        if(!asignaturaService.eliminar(id)){
            return ResponseEntity.notFound().build();
        }
        // 204 No Content: borrado, sin nada que devolver
        return ResponseEntity.noContent().build();
    }
}
