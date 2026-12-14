import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { inject, Injectable} from '@angular/core';
import { catchError, Observable, throwError } from 'rxjs';
import { Asignatura } from '../models/asignatura';

@Injectable({ providedIn: 'root' })
export class AsignaturaService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:3000/api/asignaturas';

  // ===== 3 MÉTODOS (uno por endpoint del controller) =====
  // Patrón: this.http.VERBO<Tipo>(url, datos?) + .pipe(catchError(...))

  // GET /api/asignaturas -> lista de todas
  getAsignaturas(): Observable<Asignatura[]> {
    return this.http.get<Asignatura[]>(this.apiUrl).pipe(catchError(this.manejarError));
  }
  // GET /api/asignaturas/{id}
  getAsignatura(id: number): Observable<Asignatura> {
    return this.http.get<Asignatura>(`${this.apiUrl}/${id}`).pipe(catchError(this.manejarError));
  }
  // POST /api/asignaturas -> crea; "asignatura" viaja como JSON
  crearAsignaturas(asignatura: Asignatura): Observable<Asignatura> {
    return this.http.post<Asignatura>(this.apiUrl, asignatura).pipe(catchError(this.manejarError));
  }
  // PUT /api/asignaturas/{id} -> modifica la asignatura con ese id
  actualizarAsignatura(id: number, asignatura: Asignatura): Observable<Asignatura> {
    return this.http
      .put<Asignatura>(`${this.apiUrl}/${id}`, asignatura)
      .pipe(catchError(this.manejarError));
  }
  // DELETE /api/asignaturas/{id} -> borra; void = la respuesta no trae datos
  eliminarAsignatura(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(catchError(this.manejarError));
  }

  // ===== 4 TRATAMIENTO DE ERRORES =====
  private manejarError(error: HttpErrorResponse){
    let mensaje: string;

  if(error.status === 0){
    mensaje = 'No se puede conectar con la API. ¿Está arrancado el backend?';
  } else{
    mensaje = error.error?.message || `Error ${error.status} al comunicarse con la api`
  };

  return throwError(() => new Error(mensaje))
  };


}
