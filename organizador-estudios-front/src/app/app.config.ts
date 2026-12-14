// ===== 1 IMPORTACIONES =====
// Tipo de la configuración y escucha de errores globales del navegador
import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
// Router y opción para recibir los parámetros de la URL como input
import { provideRouter, withComponentInputBinding } from '@angular/router';
// / La tabla de rutas de la aplicación
import { routes } from './app.routes';
// HttpClient: la herramienta para hacer peticiones a la API
import { provideHttpClient } from '@angular/common/http';

// ===== 2 CONFIGURACIÓN GLOBAL =====
export const appConfig: ApplicationConfig = {
  providers: [
    // Captura errores no controlados del navegador
    provideBrowserGlobalErrorListeners(),
    // Activa las rutas; el :id de la URL llegará al componente como input
    provideRouter(routes,withComponentInputBinding()),
    // Activa HttpClient: sin esto, el servicio no puede llamar a la API
    provideHttpClient()
  ]
};
