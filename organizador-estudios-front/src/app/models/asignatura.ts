// Molde de una asignatura, coincide con el JSON que devuelve la API
// export para poder usarlo en el servicio y los componentes
export interface Asignatura {
  // (?) Opcional, una asignatura nueva no tiene id lo pone SQL
  id?: number;
  // Obligatorio
  nombre: String;
  // Opcional
  profesor?: String;
  // Opcional
  curso?: String;
  // Opcional
  color?: String;
}
