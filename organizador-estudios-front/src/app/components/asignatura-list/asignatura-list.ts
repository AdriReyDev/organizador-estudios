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

  //Pide la lista al servicio y la guarda en la singal
  cargarAsignaturas():void {
    this.asignaturaService.getAsignaturas().subscribe({
      // Si llega: mete los datos en la caja
      next: (datos) => this.asignaturas.set(datos),

      // Si falla: guarda el mensaje de manejarError
      error: (err:Error) => this.mensajeError.set(err.message),
    });
  }

  // Borra una asignatura y recarga la lista
  eliminar(id: number):void{
    // Pregunta antes de borrar, si se pulsa cancelar se sale
    if(!confirm('Seguro que quieres borrar esta asignatura?')){
      return
    }
    // Pide al servicio el delete y espera la respuesta
   this.asignaturaService.eliminarAsignatura(id).subscribe({
    next: () => this.cargarAsignaturas(),
    error: (err: Error) => this.mensajeError.set(err.message)
   });
  }
}
