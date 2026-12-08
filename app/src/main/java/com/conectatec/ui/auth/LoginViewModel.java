package com.conectatec.ui.auth;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.conectatec.data.SessionManager;
import com.conectatec.data.model.LoginResponse;
import com.conectatec.data.repository.AuthRepository;
import com.conectatec.ui.common.UiState;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class LoginViewModel extends ViewModel {

    // Resultado de Iniciar sesión con correo y contraseña (UX-A2)
    public static final class ResultadoLogin {
        public enum Tipo { CARGANDO, EXITO, CREDENCIALES, BLOQUEADA, DESACTIVADA, SIN_CONEXION, SERVIDOR }

        public final Tipo tipo;
        public final String rol;
        public final int minutos;

        private ResultadoLogin(Tipo tipo, String rol, int minutos) {
            this.tipo = tipo;
            this.rol = rol;
            this.minutos = minutos;
        }

        static ResultadoLogin de(Tipo tipo) { return new ResultadoLogin(tipo, null, 0); }
    }

    private static final long ESPERA_SIMULADA_MS = 1200;

    private final AuthRepository authRepository;
    private final SessionManager sessionManager;
    private final Executor executor;
    private final MutableLiveData<ResultadoLogin> resultado = new MutableLiveData<>();

    private final MutableLiveData<UiState<String>> state = new MutableLiveData<>();

    @Inject
    public LoginViewModel(AuthRepository authRepository, SessionManager sessionManager) {
        this.authRepository = authRepository;
        this.sessionManager = sessionManager;
        this.executor       = Executors.newSingleThreadExecutor();
    }

    /** Constructor package-private para tests unitarios. */
    LoginViewModel(AuthRepository authRepository, SessionManager sessionManager, Executor executor) {
        this.authRepository = authRepository;
        this.sessionManager = sessionManager;
        this.executor       = executor;
    }

    public LiveData<UiState<String>> getState() {
        return state;
    }

    public LiveData<ResultadoLogin> getResultado() {
        return resultado;
    }

    // Envía correo y contraseña; el resultado llega por getResultado()
    public void iniciarSesion(String correo, String contrasena) {
        resultado.setValue(ResultadoLogin.de(ResultadoLogin.Tipo.CARGANDO));
        executor.execute(() -> {
            try {
                Thread.sleep(ESPERA_SIMULADA_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            ResultadoLogin r = simularServidor(correo, contrasena);
            if (r.tipo == ResultadoLogin.Tipo.EXITO) {
                sessionManager.guardarSesion("jwt-de-prueba", r.rol, nombreDePrueba(r.rol));
                sessionManager.guardarCorreo(correo);
            }
            resultado.postValue(r);
        });
    }

    // TODO: llamar a AuthService.login(correo, contrasena): 200 → rol; 401 → CREDENCIALES;
    //  423 → BLOQUEADA con minutos; 403 → DESACTIVADA; sin respuesta en 15 s → SIN_CONEXION; 5xx → SERVIDOR.
    // Mientras no hay servidor, el rol sale del inicio del correo (admin…, docente…, pendiente…; si no, alumno).
    private ResultadoLogin simularServidor(String correo, String contrasena) {
        String c = correo.toLowerCase(java.util.Locale.ROOT);
        if (contrasena.equals("incorrecta")) return ResultadoLogin.de(ResultadoLogin.Tipo.CREDENCIALES);
        if (c.startsWith("bloqueada")) return new ResultadoLogin(ResultadoLogin.Tipo.BLOQUEADA, null, 5);
        if (c.startsWith("desactivada")) return ResultadoLogin.de(ResultadoLogin.Tipo.DESACTIVADA);
        if (c.startsWith("sinred")) return ResultadoLogin.de(ResultadoLogin.Tipo.SIN_CONEXION);
        if (c.startsWith("servidor")) return ResultadoLogin.de(ResultadoLogin.Tipo.SERVIDOR);
        String rol = c.startsWith("admin") ? "ADMIN"
                : c.startsWith("docente") ? "DOCENTE"
                : c.startsWith("pendiente") ? "PENDIENTE"
                : "ESTUDIANTE";
        return new ResultadoLogin(ResultadoLogin.Tipo.EXITO, rol, 0);
    }

    // Nombres de las pantallas de Figma, para que los datos de prueba coincidan con la propuesta
    private static String nombreDePrueba(String rol) {
        switch (rol) {
            case "ADMIN":   return "Luis Miguel Ramírez";
            case "DOCENTE": return "Carlos Bautista";
            default:        return "Ana López Ruiz";
        }
    }

    /**
     * Valida el dominio del email y, si es institucional, llama al backend.
     * El estado resultante se emite en getState():
     *   - UiState.Error si el dominio no es válido
     *   - UiState.Loading mientras se espera respuesta del backend
     *   - UiState.Success<String> con el rol si el backend responde OK
     *   - UiState.Error con mensaje si el backend falla
     */
    public void loginConGoogle(String idToken, String email) {
        // TODO: reactivar cuando el dominio institucional esté configurado en AuthConstants
        // if (!AuthConstants.esDominioValido(email)) {
        //     state.setValue(new UiState.Error<>("Solo se permiten cuentas " + AuthConstants.DOMINIO_INSTITUCIONAL));
        //     return;
        // }

        state.setValue(UiState.Loading.get());
        executor.execute(() -> {
            try {
                LoginResponse resp = authRepository.loginConGoogle(idToken);
                sessionManager.guardarSesion(resp.jwt, resp.rol, resp.nombre);
                state.postValue(new UiState.Success<>(resp.rol));
            } catch (Exception e) {
                String msg = e.getMessage() != null ? e.getMessage() : "Error de autenticación";
                state.postValue(new UiState.Error<>(msg));
            }
        });
    }
}
