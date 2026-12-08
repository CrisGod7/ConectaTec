# Pendientes del back (rama `mejora-pantallas`)

El front de la propuesta de mejora de pantallas ya está hecho para **Acceso y registro (AUT)**, **Administrativo (ADM)** y **Ajustes (COM-01)**.
Docente y Alumno siguen con el diseño anterior. Cada punto donde hay que conectar el servidor está marcado
en el código con `// TODO: llamar a …`; esta es la lista.

## Acceso y registro

| Archivo | Qué conectar |
|---|---|
| `ui/auth/LoginViewModel.java` → `simularServidor()` | `AuthService.login(correo, contrasena)`. Respuestas que la pantalla ya maneja: 200 → rol; 401 → credenciales; 423 → bloqueada (minutos); 403 → desactivada; sin respuesta en 15 s → sin conexión; 5xx → error del servidor |
| `ui/auth/registro/RegistroVerificandoFragment.java` → `registrar()` | `AuthService.registrar(nombre, correo, contrasena, foto)`; la pantalla avanza tres pasos (datos, foto, verificación) y si la foto se rechaza muestra el motivo |
| `ui/splash/SplashActivity.java` | `AuthService.validarToken()`; si expiró, abrir Login con `LoginActivity.EXTRA_SESION_EXPIRADA` |
| `ui/auth/WaitingApprovalActivity.java` | `AuthService.miSolicitud()` para nombre y correo de la solicitud |
| `ui/common/Sesion.java` → `cerrar()` | `AuthService.logout()` |

La sesión se guarda en `data/SessionManager.java` (jwt, rol, nombre y ahora también correo).

## Administrativo

Todos los datos salen de `ui/admin/DatosPruebaAdmin.java` (usuarios, grupos y tareas). Al reemplazarla por los
servicios, los conteos de las pantallas salen solos.

| Archivo | Qué conectar |
|---|---|
| `ui/admin/dashboard/AdminDashboardFragment.java` | Resumen: usuarios por rol, pendientes, grupos activos, tareas por tipo y calificaciones por rango |
| `ui/admin/usuarios/AdminUsuariosFragment.java` | `UsuariosService.cambiarRol(id, rol)` desde la pestaña Pendientes |
| `ui/admin/usuarios/AdminUsuarioDetalleFragment.java` | `UsuariosService.cambiarRol`, `activar`, `desactivar`, `eliminar` |
| `ui/admin/grupos/AdminGrupoDetalleFragment.java` | `GruposService.activar`, `desactivar`, `eliminar` |
| `ui/admin/perfil/AdminPerfilFragment.java` | `UsuariosService.miPerfil()` (nombre, correo y foto) |

## Ajustes

| Archivo | Qué conectar |
|---|---|
| `ui/common/ajustes/AjustesFragment.java` | `NotificacionesService.guardarPreferencia(tipo, activo)` para Tareas nuevas, Recordatorios, Calificaciones, Mensajes y Avisos del grupo (hoy se guardan solo en el teléfono) |

## Cómo probar sin servidor

En Iniciar sesión, el rol sale del inicio del correo (la contraseña puede ser cualquiera):
`admin…`, `docente…`, `pendiente…`; cualquier otro correo entra como Alumno.
Contraseña `incorrecta` → error 401. Correos `bloqueada…`, `desactivada…`, `sinred…` y `servidor…` → sus errores.
En el registro, un correo que empieza con `rechazo` muestra la foto rechazada.
