package com.conectatec.ui.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import androidx.annotation.Nullable;

import com.conectatec.data.SessionManager;
import com.conectatec.ui.admin.MainAdminActivity;
import com.conectatec.ui.auth.LoginActivity;
import com.conectatec.ui.auth.WaitingApprovalActivity;
import com.conectatec.ui.docente.MainDocenteActivity;
import com.conectatec.ui.estudiante.MainEstudianteActivity;

import java.util.Locale;

import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.components.SingletonComponent;

// Abre el módulo de cada rol y cierra sesión sin poder volver atrás (UX-A2, UX-A7).
public final class Sesion {

    @EntryPoint
    @InstallIn(SingletonComponent.class)
    public interface Acceso {
        SessionManager sessionManager();
    }

    private Sesion() {}

    public static SessionManager manager(Context ctx) {
        return EntryPointAccessors.fromApplication(ctx.getApplicationContext(), Acceso.class).sessionManager();
    }

    // Pantalla de entrada de cada rol; null si el rol no se reconoce
    @Nullable
    public static Class<? extends Activity> destinoPorRol(@Nullable String rol) {
        if (rol == null) return null;
        switch (rol.toUpperCase(Locale.ROOT)) {
            case "ADMIN":
            case "ADMINISTRADOR":
            case "ADMINISTRATIVO": return MainAdminActivity.class;
            case "DOCENTE":        return MainDocenteActivity.class;
            case "ESTUDIANTE":
            case "ALUMNO":         return MainEstudianteActivity.class;
            case "PENDIENTE":      return WaitingApprovalActivity.class;
            default:               return null;
        }
    }

    // Abre el módulo del rol borrando la pila: Atrás ya no regresa a Login ni al registro
    public static boolean abrirModulo(Activity origen, @Nullable String rol) {
        Class<? extends Activity> destino = destinoPorRol(rol);
        if (destino == null) return false;
        Intent intent = new Intent(origen, destino);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        origen.startActivity(intent);
        origen.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        return true;
    }

    // Borra la sesión guardada y regresa a Iniciar sesión
    public static void cerrar(Activity origen) {
        // TODO: llamar a AuthService.logout() para invalidar el token en el servidor
        manager(origen).cerrarSesion();
        Intent intent = new Intent(origen, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        origen.startActivity(intent);
        origen.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
