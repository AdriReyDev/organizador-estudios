import { Component, inject, OnInit, signal } from '@angular/core';
import { AsignaturaService } from '../../services/asignatura-service';
import { Asignatura } from '../../models/asignatura';

@Component({
  imports: [],
  selector: 'app-asignatura-list',
  styleUrl: './asignatura-list.css',
  templateUrl: './asignatura-list.html',
})
export class AsignaturaList implements OnInit{
  private asignaturaService = inject(AsignaturaService);
// Lista de asignaturas; empieza vacía []
  asignaturas = signal<Asignatura[]>([]);
// Texto de error; vacio = no hay error
  mensajeError = signal('');

  // Al abrir la pantalla
  ngOnInit(): void {
    this.cargarAsignaturas();
  }

  // METODOS
  cargarAsignaturas():void {
    this.asignaturaService.getAsignaturas().subscribe({
      // Si llega: mete los datos en la caja
      next: (datos) => this.asignaturas.set(datos),

      // Si falla: guarda el mensaje de manejarError
      error: (err:Error) => this.mensajeError.set(err.message),
    });
  }
}
