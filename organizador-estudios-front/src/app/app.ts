//  ==========1 IMPORTACIONES ==========
// traemos las piezas que vamos a usar
import { Component } from '@angular/core';
// RouterLink: enlaces sin recargar, RouterOutlet = hueco donde sale la pantalla
import { RouterLink, RouterOutlet } from '@angular/router';

//  ========== 2 CONFIGURACION ==========
//  le decimos a Angular cómo es este componente
@Component({
  imports: [RouterOutlet, RouterLink],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})

//  ========== 3 CLASE ==========
// Los datos del componente
export class App {
  protected readonly titulo = "Organizador de estudios"
}
