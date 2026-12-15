import { Routes } from '@angular/router';
import { AsignaturaList } from './components/asignatura-list/asignatura-list';

export const routes: Routes = [
// Si la URL está vacía, manda a /asignaturas
  { path: '', redirectTo: 'asignaturas', pathMatch: 'full' },
  {path:'asignaturas', component:AsignaturaList}
];
