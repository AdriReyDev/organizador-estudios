// ===== 1 PAQUETE =====
// Carpeta donde vive este archivo
package com.organizador.estudios.entity;

// ===== 2 IMPORTACIONES =====
// Anotaciones de JPA para enlazar la clase con la tabla (@Entity, @Table, @Id...)
import jakarta.persistence.*;

// ===== 3 ENTIDAD =====
// Indica que esta clase representa una tabla de la base de datos
@Entity
// Nombre exacto de la tabla en MySQL
@Table(name = "asignatura")
public class Asignatura {

    // ===== 4 ATRIBUTOS (una columna = un atributo) =====
    // Clave primaria de la tabla
    @Id
    // El valor lo genera MySQL con AUTO_INCREMENT
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Columna id (INT -> Integer)
    private Integer id;

    // Columna nombre (VARCHAR -> String), obligatoria y única
    private String nombre;
    // Columna profesor, opcional
    private String profesor;
    // Columna curso, opcional (ej: "2º DAM")
    private String curso;
    // Columna color, opcional (ej: "#3A86FF")
    private String color;

    // ===== 5 CONSTRUCTOR =====
    // Constructor vacío: JPA lo usa para crear el objeto al leer una fila
    public Asignatura() {
    }

    // ===== 6 GETTERS Y SETTERS =====
    // Spring y la conversión a JSON los usan para leer y escribir cada atributo

    // Devuelve el id
    public Integer getId() {
        return id;
    }

    // Cambia el id
    public void setId(Integer id) {
        this.id = id;
    }

    // Devuelve el nombre
    public String getNombre() {
        return nombre;
    }

    // Cambia el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve el profesor
    public String getProfesor() {
        return profesor;
    }

    // Cambia el profesor
    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    // Devuelve el curso
    public String getCurso() {
        return curso;
    }

    // Cambia el curso
    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Devuelve el color
    public String getColor() {
        return color;
    }

    // Cambia el color
    public void setColor(String color) {
        this.color = color;
    }
}